/**
 * This class is part of the Programming the Internet of Things
 * project, and is available via the MIT License, which can be
 * found in the LICENSE file at the top level of this repository.
 */

package programmingtheiot.gda.system;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

import programmingtheiot.common.ConfigConst;
import programmingtheiot.common.ConfigUtil;
import programmingtheiot.common.IDataMessageListener;
import programmingtheiot.common.ResourceNameEnum;
import programmingtheiot.data.SystemPerformanceData;

/**
 * Fully implemented SystemPerformanceManager.
 */
public class SystemPerformanceManager
{
	// static
	private static final Logger _Logger = Logger.getLogger(SystemPerformanceManager.class.getName());

	// private vars
	private int pollRate = ConfigConst.DEFAULT_POLL_CYCLES;
	private boolean isStarted = false;

	private String locationID = ConfigConst.NOT_SET;
	private IDataMessageListener dataMsgListener = null;

	private ScheduledExecutorService schedExecSvc = null;
	private SystemCpuUtilTask sysCpuUtilTask = null;
	private SystemMemUtilTask sysMemUtilTask = null;
	private SystemDiskUtilTask sysDiskUtilTask = null;

	private Runnable taskRunner = null;

	// constructors
	public SystemPerformanceManager()
	{
		_Logger.info("Initializing SystemPerformanceManager...");

		this.pollRate = ConfigUtil.getInstance().getInteger(
			ConfigConst.GATEWAY_DEVICE, ConfigConst.POLL_CYCLES_KEY, ConfigConst.DEFAULT_POLL_CYCLES);

		if (this.pollRate <= 0)
		{
			this.pollRate = ConfigConst.DEFAULT_POLL_CYCLES;
		}

		this.schedExecSvc = Executors.newScheduledThreadPool(1);

		this.sysCpuUtilTask = new SystemCpuUtilTask();
		this.sysMemUtilTask = new SystemMemUtilTask();
		this.sysDiskUtilTask = new SystemDiskUtilTask();

		this.locationID = ConfigUtil.getInstance().getProperty(
			ConfigConst.GATEWAY_DEVICE, ConfigConst.LOCATION_ID_PROP, ConfigConst.NOT_SET);

		this.taskRunner = () -> this.handleTelemetry();

		_Logger.info("SystemPerformanceManager initialized for location ID: " + this.locationID);
	}

	// public methods

	public void handleTelemetry()
	{
		float cpuUtil = this.sysCpuUtilTask.getTelemetryValue();
		float memUtil = this.sysMemUtilTask.getTelemetryValue();
		float diskUtil = this.sysDiskUtilTask.getTelemetryValue();

		// Change log level to INFO for visibility during testing
		_Logger.info("CPU utilization: " + cpuUtil + "%, Mem utilization: " + memUtil + "%, Disk utilization: " + diskUtil + "%");

		SystemPerformanceData spd = new SystemPerformanceData();
		spd.setLocationID(this.locationID);
		spd.setCpuUtilization(cpuUtil);
		spd.setMemoryUtilization(memUtil);
		spd.setDiskUtilization(diskUtil);

		if (this.dataMsgListener != null)
		{
			this.dataMsgListener.handleSystemPerformanceMessage(ResourceNameEnum.GDA_SYSTEM_PERF_MSG_RESOURCE, spd);
			_Logger.fine("SystemPerformanceData sent to listener.");
		}
		else
		{
			_Logger.fine("No IDataMessageListener registered. Skipping message dispatch.");
		}
	}

	public void setDataMessageListener(IDataMessageListener listener)
	{
		if (listener != null)
		{
			this.dataMsgListener = listener;
			_Logger.info("IDataMessageListener successfully registered with SystemPerformanceManager.");
		}
		else
		{
			_Logger.warning("Attempted to register null listener. Ignoring.");
		}
	}

	public boolean startManager()
	{
		if (!this.isStarted)
		{
			_Logger.info("Starting SystemPerformanceManager...");
			this.schedExecSvc.scheduleAtFixedRate(this.taskRunner, 1L, this.pollRate, TimeUnit.SECONDS);
			this.isStarted = true;
		}
		else
		{
			_Logger.info("SystemPerformanceManager already running.");
		}

		return this.isStarted;
	}

	public boolean stopManager()
	{
		try
		{
			this.schedExecSvc.shutdown();
			this.isStarted = false;
			_Logger.info("SystemPerformanceManager stopped.");
			return true;
		}
		catch (Exception e)
		{
			_Logger.warning("Error stopping SystemPerformanceManager: " + e.getMessage());
			return false;
		}
	}
}

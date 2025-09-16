/**
 * This class is part of the Programming the Internet of Things
 * project, and is available via the MIT License, which can be
 * found in the LICENSE file at the top level of this repository.
 * 
 * You may find it more helpful to your design to adjust the
 * functionality, constants and interfaces (if there are any)
 * provided within in order to meet the needs of your specific
 * Programming the Internet of Things project.
 */

package programmingtheiot.gda.system;

import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.util.logging.Logger;

import programmingtheiot.common.ConfigConst;

/**
 * System CPU Utilization Task
 * 
 * Retrieves CPU utilization (average across all cores) as a float.
 */
public class SystemCpuUtilTask extends BaseSystemUtilTask
{
	// Optional logger
	private static final Logger _Logger = Logger.getLogger(SystemCpuUtilTask.class.getName());

	/**
	 * Default constructor.
	 */
	public SystemCpuUtilTask()
	{
		super(ConfigConst.NOT_SET, ConfigConst.DEFAULT_TYPE_ID);
	}

	/**
	 * Get CPU telemetry value (average CPU load across all cores).
	 * 
	 * @return CPU utilization as a float
	 */
	@Override
	public float getTelemetryValue()
	{
		OperatingSystemMXBean mxBean = ManagementFactory.getOperatingSystemMXBean();
		double cpuUtil = mxBean.getSystemLoadAverage();

		_Logger.fine("CPU Utilization: " + cpuUtil);

		return (float) cpuUtil;
	}
}

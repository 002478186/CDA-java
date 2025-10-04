/**
 * This class is part of the Programming the Internet of Things
 * project, and is available via the MIT License, which can be
 * found in the LICENSE file at the top level of this repository.
 */

package programmingtheiot.gda.app;

import java.util.logging.Level;
import java.util.logging.Logger;

import programmingtheiot.common.ConfigConst;
import programmingtheiot.common.ConfigUtil;
import programmingtheiot.common.IDataMessageListener;
import programmingtheiot.common.ResourceNameEnum;

import programmingtheiot.data.ActuatorData;
import programmingtheiot.data.SensorData;
import programmingtheiot.data.SystemPerformanceData;
import programmingtheiot.data.SystemStateData;

import programmingtheiot.gda.connection.CloudClientConnector;
import programmingtheiot.gda.connection.CoapServerGateway;
import programmingtheiot.gda.connection.IPersistenceClient;
import programmingtheiot.gda.connection.IPubSubClient;
import programmingtheiot.gda.connection.IRequestResponseClient;
import programmingtheiot.gda.connection.MqttClientConnector;
import programmingtheiot.gda.connection.RedisPersistenceAdapter;
import programmingtheiot.gda.connection.SmtpClientConnector;
import programmingtheiot.gda.system.SystemPerformanceManager;

/**
 * Core data orchestrator for the Gateway Device Application (GDA).
 * Implements IDataMessageListener for callback support and coordination.
 */
public class DeviceDataManager implements IDataMessageListener
{
	// static logger
	private static final Logger _Logger =
		Logger.getLogger(DeviceDataManager.class.getName());
	
	// private variables
	private boolean enableMqttClient = true;
	private boolean enableCoapServer = false;
	private boolean enableCloudClient = false;
	private boolean enableSmtpClient = false;
	private boolean enablePersistenceClient = false;
	private boolean enableSystemPerf = false;
	
	private IPubSubClient mqttClient = null;
	private IPubSubClient cloudClient = null;
	private IPersistenceClient persistenceClient = null;
	private IRequestResponseClient smtpClient = null;
	private CoapServerGateway coapServer = null;
	private SystemPerformanceManager sysPerfMgr = null;
	
	
	// constructors
	
	public DeviceDataManager()
	{
		super();
		_Logger.info("Initializing DeviceDataManager using configuration settings...");
		initConnections();
	}
	
	public DeviceDataManager(
		boolean enableMqttClient,
		boolean enableCoapServer,
		boolean enableCloudClient,
		boolean enableSmtpClient,
		boolean enablePersistenceClient)
	{
		super();
		
		this.enableMqttClient = enableMqttClient;
		this.enableCoapServer = enableCoapServer;
		this.enableCloudClient = enableCloudClient;
		this.enableSmtpClient = enableSmtpClient;
		this.enablePersistenceClient = enablePersistenceClient;
		
		initConnections();
	}
	
	
	// public methods (IDataMessageListener)
	
	@Override
	public boolean handleActuatorCommandResponse(ResourceNameEnum resourceName, ActuatorData data)
	{
		if (data != null) {
			_Logger.info("Handling actuator response: " + data.getName());
			
			if (data.hasError()) {
				_Logger.warning("ActuatorData error flag set: " + data.toString());
			}
			return true;
		}
		
		_Logger.warning("Null ActuatorData received in handleActuatorCommandResponse.");
		return false;
	}

	@Override
	public boolean handleActuatorCommandRequest(ResourceNameEnum resourceName, ActuatorData data)
	{
		if (data != null) {
			_Logger.info("Handling actuator command request: " + data.getName());
			return true;
		}
		return false;
	}

	@Override
	public boolean handleIncomingMessage(ResourceNameEnum resourceName, String msg)
	{
		if (msg != null && !msg.isEmpty()) {
			_Logger.info("Handling incoming message: " + msg);
			return true;
		}
		
		_Logger.warning("Empty or null message received in handleIncomingMessage.");
		return false;
	}

	@Override
	public boolean handleSensorMessage(ResourceNameEnum resourceName, SensorData data)
	{
		if (data != null) {
			_Logger.info("Handling sensor message: " + data.getName());
			
			if (data.hasError()) {
				_Logger.warning("SensorData error flag set.");
			}
			return true;
		}
		return false;
	}

	@Override
	public boolean handleSystemPerformanceMessage(ResourceNameEnum resourceName, SystemPerformanceData data)
	{
		if (data != null) {
			_Logger.info("Handling system performance message: " + data.getName());
			
			if (data.hasError()) {
				_Logger.warning("SystemPerformanceData error flag set.");
			}
			return true;
		}
		return false;
	}
	
	
	public void setActuatorDataListener(String name, IActuatorDataListener listener)
	{
		// Optional - left as placeholder for future extension (not used in NoComms test)
	}
	
	public void startManager()
	{
		_Logger.info("Starting DeviceDataManager...");
		
		if (this.sysPerfMgr != null) {
			this.sysPerfMgr.startManager();
			_Logger.info("SystemPerformanceManager started.");
		} else {
			_Logger.info("SystemPerformanceManager not enabled - skipping start.");
		}
	}
	
	public void stopManager()
	{
		_Logger.info("Stopping DeviceDataManager...");
		
		if (this.sysPerfMgr != null) {
			this.sysPerfMgr.stopManager();
			_Logger.info("SystemPerformanceManager stopped.");
		}
	}
	
	
	// private helper methods
	
	/**
	 * Initializes the enabled connections. This will NOT start them,
	 * but only create instances for later use in startManager() and stopManager().
	 */
	private void initConnections()
	{
		ConfigUtil configUtil = ConfigUtil.getInstance();
		
		this.enableSystemPerf =
			configUtil.getBoolean(ConfigConst.GATEWAY_DEVICE, ConfigConst.ENABLE_SYSTEM_PERF_KEY);
		
		if (this.enableSystemPerf) {
			this.sysPerfMgr = new SystemPerformanceManager();
			this.sysPerfMgr.setDataMessageListener(this);
			_Logger.info("SystemPerformanceManager initialized and listener set.");
		}
		
		if (this.enableMqttClient) {
			// Placeholder for MQTT
			this.mqttClient = null;
			_Logger.fine("MQTT Client enable flag is true (pending implementation).");
		}
		
		if (this.enableCoapServer) {
			this.coapServer = null;
			_Logger.fine("CoAP Server enable flag is true (pending implementation).");
		}
		
		if (this.enableCloudClient) {
			this.cloudClient = null;
			_Logger.fine("Cloud Client enable flag is true (pending implementation).");
		}
		
		if (this.enableSmtpClient) {
			this.smtpClient = null;
			_Logger.fine("SMTP Client enable flag is true (pending implementation).");
		}
		
		if (this.enablePersistenceClient) {
			this.persistenceClient = null;
			_Logger.fine("Persistence Client enable flag is true (pending implementation).");
		}
	}
}

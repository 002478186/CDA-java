/**
 * This class is part of the Programming the Internet of Things
 * project, and is available via the MIT License, which can be
 * found in the LICENSE file at the top level of this repository.
 */

package programmingtheiot.data;

import java.util.logging.Logger;
import com.google.gson.Gson;

/**
 * DataUtil - provides JSON serialization and deserialization for all data objects.
 */
public class DataUtil
{
	// static
	private static final Logger _Logger = Logger.getLogger(DataUtil.class.getName());
	private static final DataUtil _Instance = new DataUtil();

	/**
	 * Returns the Singleton instance of this class.
	 * 
	 * @return DataUtil
	 */
	public static final DataUtil getInstance()
	{
		return _Instance;
	}

	// constructors
	private DataUtil()
	{
		super();
		_Logger.info("DataUtil instance created using Gson.");
	}

	// ------------------------------------------------------------------
	// Public JSON conversion methods
	// ------------------------------------------------------------------

	/**
	 * Convert ActuatorData object to JSON string.
	 */
	public String actuatorDataToJson(ActuatorData actuatorData)
	{
		if (actuatorData == null)
		{
			_Logger.warning("ActuatorData is null - returning empty JSON string.");
			return "";
		}

		Gson gson = new Gson();
		String jsonData = gson.toJson(actuatorData);
		_Logger.fine("Serialized ActuatorData to JSON: " + jsonData);

		return jsonData;
	}

	/**
	 * Convert SensorData object to JSON string.
	 */
	public String sensorDataToJson(SensorData sensorData)
	{
		if (sensorData == null)
		{
			_Logger.warning("SensorData is null - returning empty JSON string.");
			return "";
		}

		Gson gson = new Gson();
		String jsonData = gson.toJson(sensorData);
		_Logger.fine("Serialized SensorData to JSON: " + jsonData);

		return jsonData;
	}

	/**
	 * Convert SystemPerformanceData object to JSON string.
	 */
	public String systemPerformanceDataToJson(SystemPerformanceData sysPerfData)
	{
		if (sysPerfData == null)
		{
			_Logger.warning("SystemPerformanceData is null - returning empty JSON string.");
			return "";
		}

		Gson gson = new Gson();
		String jsonData = gson.toJson(sysPerfData);
		_Logger.fine("Serialized SystemPerformanceData to JSON: " + jsonData);

		return jsonData;
	}

	/**
	 * Convert SystemStateData object to JSON string (optional).
	 */
	public String systemStateDataToJson(SystemStateData sysStateData)
	{
		if (sysStateData == null)
		{
			_Logger.warning("SystemStateData is null - returning empty JSON string.");
			return "";
		}

		Gson gson = new Gson();
		String jsonData = gson.toJson(sysStateData);
		_Logger.fine("Serialized SystemStateData to JSON: " + jsonData);

		return jsonData;
	}

	// ------------------------------------------------------------------
	// JSON to Object conversion methods
	// ------------------------------------------------------------------

	/**
	 * Convert JSON string to ActuatorData object.
	 */
	public ActuatorData jsonToActuatorData(String jsonData)
	{
		if (jsonData == null || jsonData.trim().length() == 0)
		{
			_Logger.warning("Empty or null JSON string for ActuatorData.");
			return null;
		}

		Gson gson = new Gson();
		ActuatorData actuatorData = gson.fromJson(jsonData, ActuatorData.class);
		_Logger.fine("Deserialized JSON to ActuatorData: " + actuatorData);

		return actuatorData;
	}

	/**
	 * Convert JSON string to SensorData object.
	 */
	public SensorData jsonToSensorData(String jsonData)
	{
		if (jsonData == null || jsonData.trim().length() == 0)
		{
			_Logger.warning("Empty or null JSON string for SensorData.");
			return null;
		}

		Gson gson = new Gson();
		SensorData sensorData = gson.fromJson(jsonData, SensorData.class);
		_Logger.fine("Deserialized JSON to SensorData: " + sensorData);

		return sensorData;
	}

	/**
	 * Convert JSON string to SystemPerformanceData object.
	 */
	public SystemPerformanceData jsonToSystemPerformanceData(String jsonData)
	{
		if (jsonData == null || jsonData.trim().length() == 0)
		{
			_Logger.warning("Empty or null JSON string for SystemPerformanceData.");
			return null;
		}

		Gson gson = new Gson();
		SystemPerformanceData sysPerfData = gson.fromJson(jsonData, SystemPerformanceData.class);
		_Logger.fine("Deserialized JSON to SystemPerformanceData: " + sysPerfData);

		return sysPerfData;
	}

	/**
	 * Convert JSON string to SystemStateData object (optional).
	 */
	public SystemStateData jsonToSystemStateData(String jsonData)
	{
		if (jsonData == null || jsonData.trim().length() == 0)
		{
			_Logger.warning("Empty or null JSON string for SystemStateData.");
			return null;
		}

		Gson gson = new Gson();
		SystemStateData sysStateData = gson.fromJson(jsonData, SystemStateData.class);
		_Logger.fine("Deserialized JSON to SystemStateData: " + sysStateData);

		return sysStateData;
	}
}

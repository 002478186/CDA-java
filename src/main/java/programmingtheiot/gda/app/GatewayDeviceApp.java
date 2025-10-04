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

package programmingtheiot.gda.app;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.commons.cli.*;

import programmingtheiot.common.ConfigConst;
import programmingtheiot.common.ConfigUtil;
import programmingtheiot.gda.system.SystemPerformanceManager;

/**
 * Main GDA application.
 * Integrates both SystemPerformanceManager and DeviceDataManager.
 */
public class GatewayDeviceApp
{
	// static
	
	private static final Logger _Logger =
		Logger.getLogger(GatewayDeviceApp.class.getName());
	
	public static final long DEFAULT_TEST_RUNTIME = 60000L; // 1 minute default runtime
	
	// private vars
	
	private String configFile = ConfigConst.DEFAULT_CONFIG_FILE_NAME;
	
	// Managers
	private SystemPerformanceManager sysPerfMgr = null;
	private DeviceDataManager dataMgr = null;

	
	// constructors
	
	/**
	 * Default constructor.
	 */
	public GatewayDeviceApp()
	{
		super();
		
		_Logger.info("Initializing Gateway Device Application (GDA)...");
		
		// Initialize managers
		this.sysPerfMgr = new SystemPerformanceManager();
		this.dataMgr    = new DeviceDataManager();
	}
	
	
	// static
	
	/**
	 * Main entry point for GDA.
	 * 
	 * @param args Command-line arguments
	 */
	public static void main(String[] args)
	{
		Map<String, String> argMap = parseArgs(args);

		if (argMap.containsKey(ConfigConst.CONFIG_FILE_KEY)) {
			System.setProperty(ConfigConst.CONFIG_FILE_KEY, argMap.get(ConfigConst.CONFIG_FILE_KEY));
		}

		GatewayDeviceApp gwApp = new GatewayDeviceApp();
		
		gwApp.startApp();
		
		try {
			Thread.sleep(DEFAULT_TEST_RUNTIME);
		} catch (InterruptedException e) {
			// ignore
		}
		
		gwApp.stopApp(0);
	}
	
	/**
	 * Helper method to parse command-line arguments.
	 */
	private static Map<String, String> parseArgs(String[] args)
	{
		Map<String, String> argMap = new HashMap<>();
		
		if (args != null && args.length > 0) {
			CommandLineParser parser = new DefaultParser();
			Options options = new Options();

			options.addOption("c", true, "The relative or absolute path of the config file.");

			try {
				CommandLine cmdLineArgs = parser.parse(options, args);

				if (cmdLineArgs.hasOption("c")) {
					argMap.put(ConfigConst.CONFIG_FILE_KEY, cmdLineArgs.getOptionValue("c"));
				} else {
					_Logger.info("No custom config file specified. Using default.");
				}
			} catch (ParseException e) {
				_Logger.warning("Failed to parse command line args. Ignoring - using defaults.");
			}
		}

		return argMap;
	}
	
	
	// public methods
	
	/**
	 * Starts the GDA application, including all relevant managers.
	 */
	public void startApp()
	{
		_Logger.info("Starting Gateway Device App...");
		
		try {
			// Start System Performance Manager
			if (this.sysPerfMgr != null) {
				this.sysPerfMgr.startManager();
				_Logger.info("SystemPerformanceManager started successfully.");
			}
			
			// Start Device Data Manager
			if (this.dataMgr != null) {
				this.dataMgr.startManager();
				_Logger.info("DeviceDataManager started successfully.");
			}
			
			_Logger.info("GDA started successfully.");
			
		} catch (Exception e) {
			_Logger.log(Level.SEVERE, "Failed to start GDA. Exiting.", e);
			stopApp(-1);
		}
	}
	
	/**
	 * Stops all running managers and exits gracefully.
	 * 
	 * @param code Exit code
	 */
	public void stopApp(int code)
	{
		_Logger.info("Stopping Gateway Device App...");
		
		try {
			// Stop System Performance Manager
			if (this.sysPerfMgr != null) {
				this.sysPerfMgr.stopManager();
				_Logger.info("SystemPerformanceManager stopped.");
			}
			
			// Stop Device Data Manager
			if (this.dataMgr != null) {
				this.dataMgr.stopManager();
				_Logger.info("DeviceDataManager stopped.");
			}
			
			_Logger.log(Level.INFO, "GDA stopped successfully with exit code {0}.", code);
		} catch (Exception e) {
			_Logger.log(Level.SEVERE, "Failed to cleanly stop GDA. Exiting.", e);
		}
		
		System.exit(code);
	}
}

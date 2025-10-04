package programmingtheiot.gda.system;

import java.io.File;
import java.util.logging.Logger;

/**
 * Task to collect disk utilization metrics.
 */
public class SystemDiskUtilTask
{
	private static final Logger _Logger = Logger.getLogger(SystemDiskUtilTask.class.getName());
	private File rootPath;

	public SystemDiskUtilTask()
	{
		super();
		this.rootPath = new File("/");
	}

	public float getTelemetryValue()
	{
		try
		{
			long totalSpace = rootPath.getTotalSpace();
			long usableSpace = rootPath.getUsableSpace();

			if (totalSpace > 0)
			{
				float usedPercent = ((float)(totalSpace - usableSpace) / (float)totalSpace) * 100.0f;
				return usedPercent;
			}
		}
		catch (Exception e)
		{
			_Logger.warning("Error reading disk utilization: " + e.getMessage());
		}
		return 0.0f;
	}
}

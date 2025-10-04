/**
 * This class is part of the Programming the Internet of Things
 * project, and is available via the MIT License, which can be
 * found in the LICENSE file at the top level of this repository.
 */

package programmingtheiot.data;

import java.io.Serializable;
import programmingtheiot.common.ConfigConst;

/**
 * Fully implemented SensorData class.
 */
public class SensorData extends BaseIotData implements Serializable
{
	private static final long serialVersionUID = 2L;

	private float value = ConfigConst.DEFAULT_VAL;

	public SensorData()
	{
		super();
	}

	public SensorData(int sensorType)
	{
		super();
		this.setTypeID(sensorType);
	}

	public float getValue()
	{
		return this.value;
	}

	public void setValue(float val)
	{
		updateTimeStamp();
		this.value = val;
	}

	@Override
	public String toString()
	{
		StringBuilder sb = new StringBuilder(super.toString());

		sb.append(',');
		sb.append(ConfigConst.VALUE_PROP).append('=').append(this.getValue());

		return sb.toString();
	}

	@Override
	protected void handleUpdateData(BaseIotData data)
	{
		if (data instanceof SensorData)
		{
			SensorData sData = (SensorData) data;
			this.setValue(sData.getValue());
		}
	}
}

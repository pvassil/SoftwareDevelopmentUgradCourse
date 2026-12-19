package visual;

import java.util.List;

import domain.TimeSeries;
import domain.ValuePair;

class AbstractRasterBasedVisualizer {

	private double rowInterval = 2;
	private double minY = 0;
	private double maxY = 25;
	private List<ValuePair> values;
	
	protected char raster[][];
	protected int numCols = 0;
	protected int numRows = 0;
	protected TimeSeries timeseries;

	public AbstractRasterBasedVisualizer(TimeSeries timeseries) {
		if (timeseries == null) {
			throw new IllegalArgumentException("A time series is required.");
		}
		this.timeseries = timeseries;
	}

	protected char[][] produceRaster(TimeSeries timeseries) {
			//TODO: automatically compute mixY, maxY and rowInterval
			numCols = timeseries.getValues().size()+2; 
			numRows = (int)((maxY-minY)/rowInterval) + 3;
			raster = new char[numRows][numCols];
	//DEBUG: System.out.println(numRows + " " + numCols);		
			values = timeseries.getValues();
			for(int i=0; i< numRows;i++)
				for (int j=0; j<numCols; j++)
					raster[i][j] = ' ';
			
			for(ValuePair v: values){
				if (v == null || v.getPos() < 1 || v.getPos() > values.size()) {
					throw new IllegalArgumentException("Position must be between 1 and " + values.size());
				}
				double y = v.getY();
				if (Double.isNaN(y) || y < minY || y > maxY) {
					throw new IllegalArgumentException("Measurement must be between " + minY + " and " + maxY);
				}
				int col = v.getPos() + 1;
				int row = (int) ((maxY - y) / rowInterval);
				raster[row][col]='@';
			}
			for (int i = 0; i< numRows; i++)
				raster[i][1] = '|';
			for (int i = 0; i< numCols; i++)
				raster[numRows-2][i] = '~';
			
			if(numRows > 5){
				raster[0][0] ='v';
				raster[1][0] ='a';
				raster[2][0] ='l';
				raster[3][0] ='u';
				raster[4][0] ='e';
			}
			if(numCols > 4){
				raster[numRows-1][numCols-4] = 'T';
				raster[numRows-1][numCols-3] = 'i';
				raster[numRows-1][numCols-2] = 'm';
				raster[numRows-1][numCols-1] = 'e';
			}
			return raster;
		}

}//end class
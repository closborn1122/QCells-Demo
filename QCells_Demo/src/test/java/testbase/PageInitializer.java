package testbase;

import pages.QCellsPageElements;

public class PageInitializer extends BaseClass {

	public static QCellsPageElements getStarted;

	public static void initialize() {

		getStarted = new QCellsPageElements();

	}

}
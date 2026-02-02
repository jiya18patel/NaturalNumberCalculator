import components.naturalnumber.NaturalNumber;
import components.naturalnumber.NaturalNumber2;

/**
 * Controller class.
 *
 * @author Jiya Patel
 */
public final class NNCalcController1 implements NNCalcController {

    /**
     * Model object.
     */
    private final NNCalcModel model;

    /**
     * View object.
     */
    private final NNCalcView view;

    /**
     * Useful constants.
     */
    private static final NaturalNumber TWO = new NaturalNumber2(2),
            INT_LIMIT = new NaturalNumber2(Integer.MAX_VALUE);

    /**
     * Updates this.view to display this.model, and to allow only operations
     * that are legal given this.model.
     *
     * @param model
     *            the model
     * @param view
     *            the view
     * @ensures [view has been updated to be consistent with model]
     */
    private static void updateViewToMatchModel(NNCalcModel model, NNCalcView view) {

        NaturalNumber top = model.top();
        NaturalNumber bottom = model.bottom();

        // Update the displays to show the current numbers

        view.updateTopDisplay(top);
        view.updateBottomDisplay(bottom);

        // Enable or disable buttons based on current state

        view.updateSubtractAllowed(bottom.compareTo(top) <= 0);
        view.updateDivideAllowed(!bottom.isZero());
        view.updateRootAllowed(
                bottom.compareTo(TWO) >= 0 && bottom.compareTo(INT_LIMIT) <= 0);
        view.updatePowerAllowed(bottom.compareTo(TWO) >= 0);

    }

    /**
     * Constructor.
     *
     * @param model
     *            model to connect to
     * @param view
     *            view to connect to
     */
    public NNCalcController1(NNCalcModel model, NNCalcView view) {
        this.model = model;
        this.view = view;
        updateViewToMatchModel(model, view);
    }

    @Override
    public void processClearEvent() {
        /*
         * Get alias to bottom from model
         */
        NaturalNumber bottom = this.model.bottom();
        /*
         * Update model in response to this event
         */
        bottom.clear(); // reset to 0
        /*
         * Update view to reflect changes in model
         */
        updateViewToMatchModel(this.model, this.view);
    }

    @Override
    public void processSwapEvent() {

        // Get aliases to top and bottom from model

        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();

        //Update model in response to this event

        NaturalNumber temp = top.newInstance();
        temp.transferFrom(top);
        top.transferFrom(bottom);
        bottom.transferFrom(temp);

        //Update view to reflect changes in model

        updateViewToMatchModel(this.model, this.view);
    }

    @Override
    public void processEnterEvent() {
        //Copies the bottom number to the top.

        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();
        top.copyFrom(bottom);

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processAddEvent() {

        //Adds bottom to top and updates bottom with the result.

        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();
        top.add(bottom);
        bottom.transferFrom(top);

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processSubtractEvent() {

        //Subtracts bottom from top and updates bottom with the result.

        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();
        top.subtract(bottom); // top = top - bottom
        bottom.transferFrom(top); // bottom = result

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processMultiplyEvent() {

        //Multiplies top and bottom, and puts result into bottom.

        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();
        top.multiply(bottom);
        bottom.transferFrom(top);

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processDivideEvent() {
        //Divides top by bottom. Result in bottom, remainder in top.

        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();
        NaturalNumber remainder = top.divide(bottom); // top = quotient, remainder returned
        bottom.transferFrom(top); // bottom = quotient
        top.transferFrom(remainder); // top = remainder

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processPowerEvent() {
        //Raises top to the power of bottom (converted to int).

        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();
        int i = bottom.toInt(); // convert bottom to int for power operation
        top.power(i); // top = top ^ exponent
        bottom.transferFrom(top); // bottom = result

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processRootEvent() {
        //Computes the bottom-th root of the top and stores in bottom.

        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();
        int r = bottom.toInt(); // convert bottom to int for root operation
        top.root(r); // top = rootDegree root of top
        bottom.transferFrom(top); // bottom = the result

        updateViewToMatchModel(this.model, this.view);

    }

    /**
     * Adds a digit to the end of the bottom number.
     *
     * @param digit
     *            the digit to add (0–9)
     */

    @Override
    public void processAddNewDigitEvent(int digit) {

        NaturalNumber bottom = this.model.bottom();
        bottom.multiplyBy10(digit); // shift left and add digit (like typing a number)

        updateViewToMatchModel(this.model, this.view);

    }

}

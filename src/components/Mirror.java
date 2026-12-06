package components;

import light.Ray;
import light.Segment;

public abstract class Mirror extends Component {


    public Mirror(float x, float y) {
        super(x, y);
    }

    @Override
    public boolean hasCollided(Segment seg) {
        return false;
    }

    @Override
    public void collision(Ray ray) {

    }


}

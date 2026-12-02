package components;

import light.Ray;
import light.Segment;

public class LightSource extends Component{

    public LightSource(float x, float y) {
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

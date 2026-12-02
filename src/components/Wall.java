package components;

import light.Ray;
import light.Segment;

public class Wall extends Component {

    public Wall(float x, float y) {
        super(x, y);
    }

    @Override
    public boolean hasCollided(Segment seg) {
        return true;//This method should only be called if the segment is in the grid cell; so it should always return true
    }

    @Override
    public void collision(Ray ray) {
        ray.setGrowing(false);
    }

}

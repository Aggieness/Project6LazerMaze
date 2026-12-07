package components;

import light.Ray;
import light.Segment;

public class Goal extends Component{

    public Goal(float x, float y) {
        super(x, y);
    }

    @Override
    public boolean hasCollided(Segment seg) {
        return false;
    }

    @Override
    public void collision(Ray ray) {

    }

    public String toString(){
        return "Goal @ [" + getX() + ", " + getY() + "]";
    }
}

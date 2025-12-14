package collision;

import geometry.Point;

public class CollisionInfo {
    private Point cp;
    private Collidable obj;

    public CollisionInfo(Point p, Collidable obj){
        this.cp = p;
        this.obj = obj;
    }

    // the point at which the collision occurs.
    public Point collisionPoint(){
        return this.cp;
    }

    // the collidable object involved in the collision.
    public Collidable collisionObject(){
        return this.obj;
    }
}
package game;

import collision.Collidable;
import collision.CollisionInfo;
import geometry.Line;
import geometry.Point;

import java.util.ArrayList;
import java.util.List;

public class GameEnvironment {
    private List<Collidable> collidables;
//    private

    public GameEnvironment(){
        this.collidables = new ArrayList<>();
    }

    // add the given collidable to the environment.
    public void addCollidable(Collidable c){
        this.collidables.add(c);
    }

    // removes the given collidable from the environment.
    public void removeCollidable(Collidable c) {
        this.collidables.remove(c);
    }

    // Assume an object moving from line.start() to line.end().
    // If this object will not collide with any of the collidables
    // in this collection, return null. Else, return the information
    // about the closest collision that is going to occur.
    public CollisionInfo getClosestCollision(Line trajectory){
        Point closestP = null;
        Collidable closestObj = null;
        double minDistance = Double.MAX_VALUE; // a big number in double

        for(Collidable c : this.collidables){
            Point p = trajectory.closestIntersectionToStartOfLine(c.getCollisionRectangle());
            if(p != null) {
                double dist = p.distance(trajectory.start());
                 if(dist < minDistance){
                   minDistance = dist;
                   closestP = p;
                   closestObj = c;
                }
            }
        }
        if(closestP == null){
            return  null;
        }
        return new CollisionInfo(closestP, closestObj);
    }

}
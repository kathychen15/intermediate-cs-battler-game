/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec.
 */
public class Sprite {

    private String[]art;
    private int width;
    private int height;
    private int offsetX;
    private int offsetY;
    private Screen screen;
    private int animateHit();


public String[] getArt(){
   return art;
}

public int getWidth(){
   return width;
}

public int getHeight(){
    return height;
}

public int getOffsetX(){
    return offsetX;
}

public int getOffsetY(){
    return offsetY;
}

public void setScreen( Screen screen){
    screen = this.screen;
}

public void setoffset( int x, int y){
    this.offsetX = x;
    this.offsetY = y;

}

public int animateHit(){
    
}




    
}
//   ```mermaid
// classDiagram
//     class Sprite {
//         -art: String[]
//         -width: int
//         -height: int
//         -offsetX: int
//         -offsetY: int
//         -screen: Screen
//         +getArt() String[]
//         +getWidth() int
//         +getHeight() int
//         +getOffsetX() int
//         +getOffsetY() int
//         +setScreen(screen: Screen) void
//         +animateHit() void
//     }

//     Screen ..> Sprite : draws
//     Sprite ..> Screen : animateHit() calls render() and pause()
// ```

// - Screen places the enemy's sprite at the top right and the player's at the bottom left. `Screen.draw()` adds the sprite's `offsetX` and `offsetY` to that spot.
// - When a Move hits a Character, `takeDamage()` calls `sprite.animateHit()`. It shakes the sprite by changing its offset a few times, calling `render()` and `Screen.pause()` between frames, then sets the offset back to 0.
// - `render()` reads every Character's current values through its getters, so nothing else has to tell the Screen when something changes. `animateHit()` is the one exception.
// > animateHit() can only call the Screen if the Sprite is connected to the screen. Look in the TODO: comments in Screen.java to hook this up.
// - Once a Screen exists, everything printed with `System.out.println()` also goes into the Screen's log. The last 8 lines are shown above the battle picture.




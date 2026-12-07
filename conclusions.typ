#align(center)[
    #set text(size: 36pt, weight: "bold")

    Project 3 Conclusions
]

#{
    set text(size: 14pt)
    [ #h(1fr) Henrique Pitta Laranjinha #h(1fr) Gian Peña #h(1fr) ]
}

#v(5em)

== Challenges
1. The most problematic challenge for us was getting the monsters to actually eliminate the player on contact. This was easily remedied once we realized the logic for this was very closely related to the logic for checking whether the player made contact with the goal region.
2. Minor difficulties were also faced in adding a quality-of-life feature where the player is unable to exit the window's defined area.

== What We Learned

Through this project we learned how to structure a simple real-time game loop in Java using Swing's `Timer`, where each tick updates the world state and triggers a repaint. We also gained hands-on experience with computational geometry concepts in practice: representing entities as `Polygon` objects, translating them with `Vector`s, and using intersection tests as a uniform solution for multiple problems (monster-player collisions, monster-monster bouncing, and wall detection). Finally, we learned the value of reusing existing logic. The player-elimination check fell out almost immediately once we recognized it was the same intersection pattern as the goal-region check, which saved us from writing redundant code.

#figure(
    image("project3.png", width: 250pt),
    supplement: none,
    caption: [ The game running. ]
)
#figure(
    image("code.png", width: 250pt),
    supplement: none,
    caption: [ Excerpt from GraphDisplay.java ]
)
# UNOprojectFX
Made by [Me](https://www.linkedin.com/in/yannick-vandenbulcke-700556248/) and [Jaimy Douliez](https://www.linkedin.com/in/jaimy-douliez-95132a298/)

A simple JavaFX UNO game — my first big Java project (2022–2023).

Short info
- GUI built with JavaFX.
- Core game logic in `be.kdg.uno.model`.
- Start the app via [`Launcher.main`](src/Launcher.java) or [`Main.main`](src/Main.java).
- Initial UI root: [`be.kdg.uno.view.start.StartScreenView`](src/be/kdg/uno/view/start/StartScreenView.java).

Run
- Java 11+ with JavaFX SDK installed.
- From your IDE run [`Launcher`](src/Launcher.java) or [`Main`](src/Main.java).

Files of interest
- [src/Main.java](src/Main.java)
- [src/Launcher.java](src/Launcher.java)
- [src/be/kdg/uno/view/start/StartScreenView.java](src/be/kdg/uno/view/start/StartScreenView.java)
- [src/be/kdg/uno/model/UnoGame.java](src/be/kdg/uno/model/UnoGame.java)

Notes
- Paths to resource images are absolute; consider converting them to relative paths for portability.
- Enjoy — this was built as a learning project in 2022–2023.
public void transformPlayerToMonster(int playerIndex) {
        if (playerIndex >= 0 && playerIndex < players.size()) {
            Player player = players.get(playerIndex);
            Monster monster = new Monster(player);
            players.remove(playerIndex);  // Eliminar el jugador de la lista
            monsters.add(monster);        // Agregar el nuevo monstruo a la lista
            labyrinth.updatePlayers2(null, player.getRow(), player.getCol()); // Eliminar el jugador del laberinto
            labyrinth.addMonster(player.getRow(), player.getCol(), monster); // Agregar el monstruo al laberinto
        }
}

public Monster(Player player) {
        super(String.valueOf(player.getNumber()), player.getIntelligence(), player.getStrength(), player.getHealth());
}

public void updatePlayers2(Player player, int row, int col) {
        if (player == null) {
            players[row][col] = null;
        } else {
            players[player.getRow()][player.getCol()] = player;
        }
}

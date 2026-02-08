package sweeper;

class Flag {
    private Matrix flagMap;
    private int countClosedBoxes;
    private int totalFlags;

    void start () {
        flagMap = new Matrix(Box.CLOSED);
        countClosedBoxes = Ranges.getSize().x * Ranges.getSize().y;
    }

    Box get (Coord coord) {
        return flagMap.get(coord);
    }

    public void setOpenedToBox (Coord coord) {
        flagMap.set(coord, Box.OPENED);
        countClosedBoxes--;
    }

    void toggleFlagedBox (Coord coord) {
        switch (flagMap.get(coord)) {
            case FLAGED: setClosedToBox(coord); break;
            case CLOSED: setFlagedToBox(coord); break;
        }
    }

    private void setFlagedToBox(Coord coord) {
        flagMap.set(coord,  Box.FLAGED);
    }

    private void setClosedToBox(Coord coord) {
        flagMap.set(coord,  Box.CLOSED);
    }

    void setBombedToBox(Coord coord) {
        flagMap.set(coord, Box.BOMBED);
    }

    int getCountOfClosedBoxes () {
        return countClosedBoxes;
    }

    void setOpenedToClosedBombBox (Coord coord) {
        if (flagMap.get(coord) == Box.CLOSED)
            flagMap.set(coord, Box.OPENED);
    }

    void setNobombFlagedSafeBox(Coord coord) {
        if (flagMap.get(coord) == Box.FLAGED)
            flagMap.set(coord, Box.NOBOMB);
    }


    int getCountOfFlagedBoxesAround (Coord coord) {
        int count = 0;
        for (Coord around: Ranges.getCoordsAround(coord))
            if (flagMap.get(around) == Box.FLAGED)
                count++;
        return count;
    }
}

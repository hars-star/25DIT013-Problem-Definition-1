package club.model;
interface Freezable{
    final int MAX_FREEZE_DAYS=30;
    public void freeze(int days);
    public void GetFrozenDays();
}
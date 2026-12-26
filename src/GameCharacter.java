public class GameCharacter {
        private int characterId;
        private String characterName;
        private int health;
        private int maxHealth;
        private static int idGenerator=1;

        public GameCharacter() {
                characterId=idGenerator++;
                characterName="Unknown";
                health=100;
                maxHealth=100;
        }

        public GameCharacter(String characterName, int health, int maxHealth) {
                this();
                setCharacterName(characterName);
                if(maxHealth>0) this.maxHealth=maxHealth;
                this.health=Math.min(100,this.maxHealth);
                if(health>=0 && health <=this.maxHealth) this.health=health;
        }
        public void setCharacterName(String characterName) {
                if(characterName != null && characterName.trim().isEmpty()){
                       this.characterName=characterName;
                }
        }

        public void setMaxHealth(int maxHealth) {
                if(maxHealth>0 && maxHealth>=health) this.maxHealth=maxHealth;
        }
        private boolean isValidAmount(int amount) {
                return amount>0;
        }
        public boolean heal(int amount){
                if (!isValidAmount(amount) || amount > maxHealth-health || health==0){
                        return false;
                }
                health+=amount;
                return true;
        }
        private boolean takeDamage(int amount){
                if(!isValidAmount(amount)|| health==0){
                        return false;
                }
                health=Math.max(0,health-amount);
                return true;
        }
}
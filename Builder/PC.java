package Builder;


public class PC {
    private int ram;
    private String GPU;
    private String CPU;
    private String storage;
    private String name;
    private String model;
    private String design;
    private String body;

    private PC(PCBuilder pcBuilder){
        this.ram = pcBuilder.getRam();
        this.body = pcBuilder.getBody();
    }


    public static class PCBuilder {

        private int ram;
        private String GPU;
        private String CPU;
        private String storage;
        private String name;
        private String model;
        private String design;
        private String body;

        public boolean validate(){
            if(this.ram>20){
                return false;
            }
            return true;
        }

        public PC build(){
            if(!validate()){
                return null;
            }
            PC pc = new PC(this);
            return pc;
        }

        public int getRam() {
            return ram;
        }

        public PCBuilder setRam(int ram) {
            this.ram = ram;
            return this;
        }

        public String getGPU() {
            return GPU;
        }

        public PCBuilder setGPU(String GPU) {
            this.GPU = GPU;
            return this;
        }

        public String getCPU() {
            return CPU;
        }

        public PCBuilder setCPU(String CPU) {
            this.CPU = CPU;
            return this;
        }

        public String getStorage() {
            return storage;
        }

        public PCBuilder setStorage(String storage) {
            this.storage = storage;
            return this;
        }

        public String getName() {
            return name;
        }

        public PCBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public String getModel() {
            return model;
        }

        public PCBuilder setModel(String model) {
            this.model = model;
            return this;
        }

        public String getDesign() {
            return design;
        }

        public PCBuilder setDesign(String design) {
            this.design = design;
            return this;
        }

        public String getBody() {
            return body;
        }

        public PCBuilder setBody(String body) {
            this.body = body;
            return this;
        }
    }




}

// 1. we don't know what customer wants
// 2. It is very difficult to maintain all the properties via constructors
// 3. We need to verify that all the properties are valid or not before creating the actual object
// Object
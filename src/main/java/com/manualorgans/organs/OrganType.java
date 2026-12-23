package com.manualorgans.organs;
public enum OrganType {
 HEART("heart","Сердце"), LUNGS("lungs","Лёгкие"), BRAIN("brain","Мозг"), STOMACH("stomach","Желудок"), LIVER("liver","Печень"), KIDNEYS("kidneys","Почки"), INTESTINE("intestine","Кишечник"), EYES("eyes","Глаза"), PANCREAS("pancreas","Поджелудочная железа"), BLADDER("bladder","Мочевой пузырь");
 public final String id,ru; OrganType(String i,String r){id=i;ru=r;} public static OrganType byId(String id){for(OrganType t:values())if(t.id.equals(id))return t;return null;}
}

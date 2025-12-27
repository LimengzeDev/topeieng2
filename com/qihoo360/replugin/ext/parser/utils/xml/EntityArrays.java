package com.qihoo360.replugin.ext.parser.utils.xml;

public class EntityArrays {
    private static final String[][] a = new String[][]{new String[]{"\"", "&quot;"}, new String[]{"&", "&amp;"}, new String[]{"<", "&lt;"}, new String[]{">", "&gt;"}};
    private static final String[][] b = new String[][]{new String[]{"'", "&apos;"}};

    public static String[][] a() {
        return (String[][]) b.clone();
    }

    public static String[][] b() {
        return (String[][]) a.clone();
    }
}
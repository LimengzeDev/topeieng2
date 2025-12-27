package com.qihoo360.replugin.utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;

public class IOUtils {
    public static String i(InputStream inputStream, Charset charset) throws IOException {
        StringBuilderWriter stringBuilderWriter = new StringBuilderWriter();
        d(inputStream, stringBuilderWriter, charset);
        return stringBuilderWriter.toString();
    }

    public static void d(InputStream inputStream, Writer writer, Charset charset) throws IOException {
        b(new InputStreamReader(inputStream, Charsets.a(charset)), writer);
    }

    public static long f(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        long j = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                return j;
            }
            outputStream.write(bArr, 0, read);
            j += (long) read;
        }
    }

    public static long h(Reader reader, Writer writer, char[] cArr) throws IOException {
        long j = 0;
        while (true) {
            int read = reader.read(cArr);
            if (-1 == read) {
                return j;
            }
            writer.write(cArr, 0, read);
            j += (long) read;
        }
    }

    public static int a(InputStream inputStream, OutputStream outputStream) throws IOException {
        long e = e(inputStream, outputStream);
        return e > 2147483647L ? -1 : (int) e;
    }

    public static int b(Reader reader, Writer writer) throws IOException {
        long g = g(reader, writer);
        return g > 2147483647L ? -1 : (int) g;
    }

    public static long c(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        return f(inputStream, outputStream, new byte[i]);
    }

    public static long e(InputStream inputStream, OutputStream outputStream) throws IOException {
        return c(inputStream, outputStream, 4096);
    }

    public static long g(Reader reader, Writer writer) throws IOException {
        return h(reader, writer, new char[4096]);
    }

    public static void j(String str, OutputStream outputStream, Charset charset) throws IOException {
        if (str != null) {
            outputStream.write(str.getBytes(Charsets.a(charset)));
        }
    }
}
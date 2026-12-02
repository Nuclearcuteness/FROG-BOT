package p054G1;

import android.system.Os;
import java.io.FileDescriptor;

/* renamed from: G1.h */
/* loaded from: classes3.dex */
public abstract class AbstractC1192h {
    /* renamed from: a */
    public static void m2427a(FileDescriptor fileDescriptor) {
        Os.close(fileDescriptor);
    }

    /* renamed from: b */
    public static FileDescriptor m2428b(FileDescriptor fileDescriptor) {
        return Os.dup(fileDescriptor);
    }

    /* renamed from: c */
    public static long m2429c(FileDescriptor fileDescriptor, long j8, int i8) {
        return Os.lseek(fileDescriptor, j8, i8);
    }
}

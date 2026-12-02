package p099L3;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: L3.a */
/* loaded from: classes.dex */
public final class C2791a {

    /* renamed from: e */
    public static final HashMap f9848e = new HashMap();

    /* renamed from: a */
    public final boolean f9849a;

    /* renamed from: b */
    public final File f9850b;

    /* renamed from: c */
    public final Lock f9851c;

    /* renamed from: d */
    public FileChannel f9852d;

    public C2791a(String str, File file, boolean z8) {
        Lock lock;
        this.f9849a = z8;
        this.f9850b = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap hashMap = f9848e;
        synchronized (hashMap) {
            try {
                Object obj = hashMap.get(str);
                if (obj == null) {
                    obj = new ReentrantLock();
                    hashMap.put(str, obj);
                }
                lock = (Lock) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f9851c = lock;
    }

    /* renamed from: a */
    public final void m5097a(boolean z8) {
        this.f9851c.lock();
        if (z8) {
            File file = this.f9850b;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f9852d = channel;
            } catch (IOException e3) {
                this.f9852d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e3);
            }
        }
    }

    /* renamed from: b */
    public final void m5098b() {
        try {
            FileChannel fileChannel = this.f9852d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f9851c.unlock();
    }
}

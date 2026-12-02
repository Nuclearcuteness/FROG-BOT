package p310j4;

import android.database.Cursor;
import java.io.Closeable;

/* renamed from: j4.g */
/* loaded from: classes.dex */
public final class C8937g implements AutoCloseable, Closeable {

    /* renamed from: m */
    public final /* synthetic */ int f37461m;

    /* renamed from: n */
    public final Closeable f37462n;

    public /* synthetic */ C8937g(Closeable closeable, int i8) {
        this.f37461m = i8;
        this.f37462n = closeable;
    }

    @Override // java.lang.AutoCloseable, java.io.Closeable
    public final void close() {
        switch (this.f37461m) {
            case 0:
                ((C8933c) this.f37462n).close();
                break;
            default:
                ((Cursor) this.f37462n).close();
                break;
        }
    }
}

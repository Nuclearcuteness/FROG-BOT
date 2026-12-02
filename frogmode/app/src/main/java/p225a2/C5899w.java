package p225a2;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* renamed from: a2.w */
/* loaded from: classes3.dex */
public class C5899w extends C5886j {

    /* renamed from: o */
    public final C5889m f23221o;

    /* renamed from: p */
    public final int f23222p;

    public C5899w(C5889m c5889m, int i8) {
        super(i8 == 2000 ? 2001 : i8);
        this.f23221o = c5889m;
        this.f23222p = 1;
    }

    /* renamed from: a */
    public static C5899w m9768a(IOException iOException, C5889m c5889m, int i8) {
        String message = iOException.getMessage();
        int i9 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !AbstractC6581D.m11801z(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i9 == 2007 ? new C5897u(iOException, c5889m) : new C5899w(iOException, c5889m, i9, i8);
    }

    public C5899w(String str, C5889m c5889m, int i8) {
        super(str, i8 == 2000 ? 2001 : i8);
        this.f23221o = c5889m;
        this.f23222p = 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5899w(IOException iOException, C5889m c5889m, int i8, int i9) {
        super(iOException, i8);
        if (i8 == 2000 && i9 == 1) {
            i8 = 2001;
        }
        this.f23221o = c5889m;
        this.f23222p = i9;
    }

    public C5899w(String str, IOException iOException, C5889m c5889m, int i8) {
        super(str, iOException, i8 == 2000 ? 2001 : i8);
        this.f23221o = c5889m;
        this.f23222p = 1;
    }
}

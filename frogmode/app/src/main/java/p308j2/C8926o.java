package p308j2;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
import p037E2.C0723e;
import p157S2.C4041b;
import p199X1.AbstractC5617G;
import p317k2.C8974c;

/* renamed from: j2.o */
/* loaded from: classes3.dex */
public final class C8926o implements Handler.Callback {

    /* renamed from: m */
    public final C0723e f37382m;

    /* renamed from: n */
    public final C8915d f37383n;

    /* renamed from: r */
    public C8974c f37387r;

    /* renamed from: s */
    public boolean f37388s;

    /* renamed from: t */
    public boolean f37389t;

    /* renamed from: u */
    public boolean f37390u;

    /* renamed from: q */
    public final TreeMap f37386q = new TreeMap();

    /* renamed from: p */
    public final Handler f37385p = AbstractC5617G.m9308n(this);

    /* renamed from: o */
    public final C4041b f37384o = new C4041b(1);

    public C8926o(C8974c c8974c, C8915d c8915d, C0723e c0723e) {
        this.f37387r = c8974c;
        this.f37383n = c8915d;
        this.f37382m = c0723e;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (!this.f37390u) {
            if (message.what != 1) {
                return false;
            }
            C8924m c8924m = (C8924m) message.obj;
            long j8 = c8924m.f37375a;
            TreeMap treeMap = this.f37386q;
            long j9 = c8924m.f37376b;
            Long l8 = (Long) treeMap.get(Long.valueOf(j9));
            if (l8 == null) {
                treeMap.put(Long.valueOf(j9), Long.valueOf(j8));
                return true;
            }
            if (l8.longValue() > j8) {
                treeMap.put(Long.valueOf(j9), Long.valueOf(j8));
            }
        }
        return true;
    }
}

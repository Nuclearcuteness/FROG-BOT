package p403u3;

import android.os.IBinder;
import java.util.HashMap;
import org.chromium.net.C10375b;
import p037E2.RunnableC0732n;

/* renamed from: u3.p */
/* loaded from: classes3.dex */
public final class C11297p implements IBinder.DeathRecipient {

    /* renamed from: a */
    public final String f47989a;

    /* renamed from: b */
    public final int f47990b;

    /* renamed from: c */
    public final int f47991c;

    /* renamed from: d */
    public final C11274U f47992d;

    /* renamed from: e */
    public final C10375b f47993e;

    /* renamed from: f */
    public final HashMap f47994f = new HashMap();

    /* renamed from: g */
    public final /* synthetic */ AbstractServiceC11307z f47995g;

    public C11297p(AbstractServiceC11307z abstractServiceC11307z, String str, int i8, int i9, C10375b c10375b) {
        this.f47995g = abstractServiceC11307z;
        this.f47989a = str;
        this.f47990b = i8;
        this.f47991c = i9;
        this.f47992d = new C11274U(i8, i9, str);
        this.f47993e = c10375b;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f47995g.f48025s.post(new RunnableC0732n(20, this));
    }
}

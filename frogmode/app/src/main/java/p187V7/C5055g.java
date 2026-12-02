package p187V7;

import java.nio.charset.Charset;
import p169T7.AbstractC4584a;

/* renamed from: V7.g */
/* loaded from: classes3.dex */
public final class C5055g implements Cloneable {

    /* renamed from: m */
    public EnumC5061m f20464m = EnumC5061m.f20482r;

    /* renamed from: n */
    public Charset f20465n = AbstractC4584a.f17789a;

    /* renamed from: o */
    public final boolean f20466o = true;

    /* renamed from: p */
    public final int f20467p = 1;

    /* renamed from: q */
    public final int f20468q = 30;

    /* renamed from: r */
    public final int f20469r = 1;

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C5055g clone() {
        try {
            C5055g c5055g = (C5055g) super.clone();
            String name = this.f20465n.name();
            c5055g.getClass();
            c5055g.f20465n = Charset.forName(name);
            c5055g.f20464m = EnumC5061m.valueOf(this.f20464m.name());
            return c5055g;
        } catch (CloneNotSupportedException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* renamed from: b */
    public final int m8244b() {
        return this.f20469r;
    }
}

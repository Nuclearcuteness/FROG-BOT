package p086K;

import android.graphics.Path;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p137Q0.C3620a;
import p137Q0.C3637r;
import p146R0.C3721A;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.C10535k;

/* renamed from: K.c */
/* loaded from: classes3.dex */
public final class C1970c extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f7114n;

    /* renamed from: o */
    public final /* synthetic */ int f7115o;

    /* renamed from: p */
    public final /* synthetic */ int f7116p;

    /* renamed from: q */
    public final /* synthetic */ Object f7117q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1970c(Object obj, int i8, int i9, int i10) {
        super(1);
        this.f7114n = i10;
        this.f7117q = obj;
        this.f7115o = i8;
        this.f7116p = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f7114n) {
            case 0:
                AbstractC1006T.m2108d(-this.f7115o, -this.f7116p, (AbstractC1006T) obj, (AbstractC1007U) this.f7117q);
                return C0900B.f3255a;
            default:
                C3637r c3637r = (C3637r) obj;
                C3620a c3620a = c3637r.f13185a;
                int m6769b = c3637r.m6769b(this.f7115o);
                int m6769b2 = c3637r.m6769b(this.f7116p);
                CharSequence charSequence = c3620a.f13132e;
                if (m6769b < 0 || m6769b > m6769b2 || m6769b2 > charSequence.length()) {
                    StringBuilder m517r = AbstractC0203L.m517r(m6769b, m6769b2, "start(", ") or end(", ") is out of range [0..");
                    m517r.append(charSequence.length());
                    m517r.append("], or start > end!");
                    throw new IllegalArgumentException(m517r.toString().toString());
                }
                Path path = new Path();
                C3721A c3721a = c3620a.f13131d;
                c3721a.f13506e.getSelectionPath(m6769b, m6769b2, path);
                int i8 = c3721a.f13508g;
                if (i8 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i8);
                }
                C10535k c10535k = new C10535k(path);
                c10535k.m17050h(AbstractC10102f.m16042I(0.0f, c3637r.f13190f));
                AbstractC10303E.m16448b((C10535k) this.f7117q, c10535k);
                return C0900B.f3255a;
        }
    }
}

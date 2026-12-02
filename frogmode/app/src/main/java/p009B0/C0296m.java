package p009B0;

import android.os.Bundle;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5457x;

/* renamed from: B0.m */
/* loaded from: classes3.dex */
public final class C0296m extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f961n;

    /* renamed from: o */
    public final /* synthetic */ C5457x f962o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0296m(C5457x c5457x, int i8) {
        super(1);
        this.f961n = i8;
        this.f962o = c5457x;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f961n) {
            case 0:
                C0299p c0299p = (C0299p) obj;
                C5457x c5457x = this.f962o;
                Object obj2 = c5457x.f22113m;
                if (obj2 == null && c0299p.f966A) {
                    c5457x.f22113m = c0299p;
                } else if (obj2 != null) {
                    c0299p.getClass();
                }
                return Boolean.TRUE;
            default:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "key");
                Object obj3 = this.f962o.f22113m;
                boolean z8 = true;
                if (obj3 != null && ((Bundle) obj3).containsKey(str)) {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
        }
    }
}

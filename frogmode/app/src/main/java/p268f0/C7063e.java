package p268f0;

import java.util.Map;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: f0.e */
/* loaded from: classes.dex */
public final class C7063e extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C7063e f28413o = new C7063e(1, 0);

    /* renamed from: p */
    public static final C7063e f28414p = new C7063e(1, 1);

    /* renamed from: n */
    public final /* synthetic */ int f28415n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7063e(int i8, int i9) {
        super(i8);
        this.f28415n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f28415n) {
            case 0:
                return new C7066h((Map) obj);
            default:
                return obj;
        }
    }
}

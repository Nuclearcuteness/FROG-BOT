package p223a0;

import java.util.Collection;
import java.util.List;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: a0.b */
/* loaded from: classes3.dex */
public final class C5854b extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f23079n;

    /* renamed from: o */
    public final /* synthetic */ Collection f23080o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5854b(int i8, Collection collection) {
        super(1);
        this.f23079n = i8;
        this.f23080o = collection;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f23079n) {
            case 0:
                return Boolean.valueOf(this.f23080o.contains(obj));
            case 1:
                return Boolean.valueOf(this.f23080o.contains(obj));
            default:
                return Boolean.valueOf(((List) obj).retainAll(this.f23080o));
        }
    }
}

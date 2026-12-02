package p300i5;

import com.anilili.data.model.Category;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;

/* renamed from: i5.H6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7871H6 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f32425m = 1;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f32426n;

    /* renamed from: o */
    public final /* synthetic */ Category f32427o;

    public /* synthetic */ C7871H6(InterfaceC5042c interfaceC5042c, Category category) {
        this.f32426n = interfaceC5042c;
        this.f32427o = category;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f32425m) {
            case 0:
                Category category = this.f32427o;
                if (category != null) {
                    this.f32426n.mo350c(category.getApi());
                }
                break;
            default:
                this.f32426n.mo350c(this.f32427o.getApi());
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C7871H6(Category category, InterfaceC5042c interfaceC5042c) {
        this.f32427o = category;
        this.f32426n = interfaceC5042c;
    }
}

package p420w4;

import android.graphics.drawable.ColorDrawable;
import com.anilili.MainActivity;
import java.util.Set;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p202X4.C5664j;
import p445z3.C12363D;

/* renamed from: w4.j */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11811j implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f50041m;

    /* renamed from: n */
    public final /* synthetic */ int f50042n;

    /* renamed from: o */
    public final /* synthetic */ Object f50043o;

    public /* synthetic */ C11811j(Object obj, int i8, int i9) {
        this.f50041m = i9;
        this.f50043o = obj;
        this.f50042n = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f50043o;
        int i8 = this.f50042n;
        switch (this.f50041m) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj;
                mainActivity.getWindow().setBackgroundDrawable(new ColorDrawable(i8));
                mainActivity.getWindow().getDecorView().setBackgroundColor(i8);
                break;
            default:
                Set set = C5664j.f22576a;
                C12363D.m19579p((C12363D) obj, C5664j.m9465a(i8, null), null, 6);
                break;
        }
        return c0900b;
    }
}

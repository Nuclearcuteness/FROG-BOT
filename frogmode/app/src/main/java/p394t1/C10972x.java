package p394t1;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.frogmode.skeleton.R;

/* renamed from: t1.x */
/* loaded from: classes3.dex */
public final class C10972x {

    /* renamed from: a */
    public final int f46608a;

    /* renamed from: b */
    public final Class f46609b;

    /* renamed from: c */
    public final int f46610c;

    /* renamed from: d */
    public final int f46611d;

    /* renamed from: e */
    public final /* synthetic */ int f46612e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C10972x(int i8) {
        this(R.id.tag_screen_reader_focusable, Boolean.class, 0, 28);
        this.f46612e = i8;
        switch (i8) {
            case 1:
                this(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
                break;
            case 2:
                this(R.id.tag_state_description, CharSequence.class, 64, 30);
                break;
            case 3:
                this(R.id.tag_accessibility_heading, Boolean.class, 0, 28);
                break;
            default:
                break;
        }
    }

    /* renamed from: a */
    public final Object m17892a(View view) {
        if (Build.VERSION.SDK_INT < this.f46610c) {
            Object tag = view.getTag(this.f46608a);
            if (this.f46609b.isInstance(tag)) {
                return tag;
            }
            return null;
        }
        switch (this.f46612e) {
            case 0:
                return Boolean.valueOf(AbstractC10909E.m17753c(view));
            case 1:
                return AbstractC10909E.m17751a(view);
            case 2:
                return AbstractC10911G.m17759a(view);
            default:
                return Boolean.valueOf(AbstractC10909E.m17752b(view));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        if (r0 == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:
    
        r0 = !r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008a, code lost:
    
        if (r0 == r1) goto L25;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0031. Please report as an issue. */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17893b(View view, Object obj) {
        boolean z8;
        boolean z9;
        boolean equals;
        boolean z10;
        boolean z11;
        if (Build.VERSION.SDK_INT >= this.f46610c) {
            switch (this.f46612e) {
                case 0:
                    AbstractC10909E.m17756f(view, ((Boolean) obj).booleanValue());
                    break;
                case 1:
                    AbstractC10909E.m17755e(view, (CharSequence) obj);
                    break;
                case 2:
                    AbstractC10911G.m17760b(view, (CharSequence) obj);
                    break;
                default:
                    AbstractC10909E.m17754d(view, ((Boolean) obj).booleanValue());
                    break;
            }
            return;
        }
        Object m17892a = m17892a(view);
        switch (this.f46612e) {
            case 0:
                Boolean bool = (Boolean) m17892a;
                Boolean bool2 = (Boolean) obj;
                z8 = false;
                boolean z12 = bool != null && bool.booleanValue();
                if (bool2 != null && bool2.booleanValue()) {
                    z9 = true;
                    break;
                } else {
                    z9 = false;
                    break;
                }
                break;
            case 1:
                equals = TextUtils.equals((CharSequence) m17892a, (CharSequence) obj);
                z10 = !equals;
                break;
            case 2:
                equals = TextUtils.equals((CharSequence) m17892a, (CharSequence) obj);
                z10 = !equals;
                break;
            default:
                Boolean bool3 = (Boolean) m17892a;
                Boolean bool4 = (Boolean) obj;
                z8 = false;
                boolean z13 = bool3 != null && bool3.booleanValue();
                if (bool4 != null && bool4.booleanValue()) {
                    z11 = true;
                    break;
                } else {
                    z11 = false;
                    break;
                }
                break;
        }
        if (z10) {
            View.AccessibilityDelegate m17768b = AbstractC10914J.m17768b(view);
            C10932b c10932b = m17768b == null ? null : m17768b instanceof C10930a ? ((C10930a) m17768b).f46538a : new C10932b(m17768b);
            if (c10932b == null) {
                c10932b = new C10932b();
            }
            AbstractC10914J.m17774h(view, c10932b);
            view.setTag(this.f46608a, obj);
            AbstractC10914J.m17771e(view, this.f46611d);
        }
    }

    public C10972x(int i8, Class cls, int i9, int i10) {
        this.f46608a = i8;
        this.f46609b = cls;
        this.f46611d = i9;
        this.f46610c = i10;
    }
}

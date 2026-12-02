package p358p;

import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.widget.TextView;

/* renamed from: p.d0 */
/* loaded from: classes3.dex */
public class C10440d0 extends C10446f0 {
    @Override // p358p.C10446f0
    /* renamed from: a */
    public void mo16731a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection((TextDirectionHeuristic) C10449g0.m16739e(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
    }
}

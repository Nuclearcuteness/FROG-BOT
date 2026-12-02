package p419w3;

import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import p038E3.AbstractC0762X;
import p141Q4.ViewOnClickListenerC3667H;

/* renamed from: w3.m */
/* loaded from: classes3.dex */
public final class C11754m extends AbstractC0762X {

    /* renamed from: t */
    public final TextView f49756t;

    /* renamed from: u */
    public final TextView f49757u;

    /* renamed from: v */
    public final ImageView f49758v;

    /* renamed from: w */
    public final /* synthetic */ C11760s f49759w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11754m(C11760s c11760s, View view) {
        super(view);
        this.f49759w = c11760s;
        if (Build.VERSION.SDK_INT < 26) {
            view.setFocusable(true);
        }
        this.f49756t = (TextView) view.findViewById(R.id.exo_main_text);
        this.f49757u = (TextView) view.findViewById(R.id.exo_sub_text);
        this.f49758v = (ImageView) view.findViewById(R.id.exo_icon);
        view.setOnClickListener(new ViewOnClickListenerC3667H(4, this));
    }
}

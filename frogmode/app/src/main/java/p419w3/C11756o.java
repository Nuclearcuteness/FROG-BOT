package p419w3;

import android.os.Build;
import android.view.View;
import android.widget.TextView;
import com.frogmode.skeleton.R;
import p038E3.AbstractC0762X;

/* renamed from: w3.o */
/* loaded from: classes3.dex */
public final class C11756o extends AbstractC0762X {

    /* renamed from: t */
    public final TextView f49764t;

    /* renamed from: u */
    public final View f49765u;

    public C11756o(View view) {
        super(view);
        if (Build.VERSION.SDK_INT < 26) {
            view.setFocusable(true);
        }
        this.f49764t = (TextView) view.findViewById(R.id.exo_text);
        this.f49765u = view.findViewById(R.id.exo_check);
    }
}

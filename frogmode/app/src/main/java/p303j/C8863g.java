package p303j;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import p270f2.C7148r;
import p349o.DialogInterfaceOnKeyListenerC10318n;

/* renamed from: j.g */
/* loaded from: classes3.dex */
public class C8863g {

    /* renamed from: a */
    public final C7148r f37067a;

    /* renamed from: b */
    public final int f37068b;

    public C8863g(Context context) {
        this(context, DialogInterfaceC8864h.m14700i(context, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.widget.ListAdapter] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public DialogInterfaceC8864h create() {
        C7148r c7148r = this.f37067a;
        DialogInterfaceC8864h dialogInterfaceC8864h = new DialogInterfaceC8864h((ContextThemeWrapper) c7148r.f28752c, this.f37068b);
        View view = (View) c7148r.f28756g;
        C8862f c8862f = dialogInterfaceC8864h.f37069r;
        if (view != null) {
            c8862f.f37062v = view;
        } else {
            CharSequence charSequence = (CharSequence) c7148r.f28755f;
            if (charSequence != null) {
                c8862f.f37044d = charSequence;
                TextView textView = c8862f.f37060t;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = (Drawable) c7148r.f28754e;
            if (drawable != null) {
                c8862f.f37058r = drawable;
                ImageView imageView = c8862f.f37059s;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c8862f.f37059s.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = (CharSequence) c7148r.f28757h;
        if (charSequence2 != null) {
            c8862f.m14699d(-1, charSequence2, (DialogInterface.OnClickListener) c7148r.f28758i);
        }
        CharSequence charSequence3 = (CharSequence) c7148r.f28759j;
        if (charSequence3 != null) {
            c8862f.m14699d(-2, charSequence3, (DialogInterface.OnClickListener) c7148r.f28760k);
        }
        if (c7148r.f28762m != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) ((LayoutInflater) c7148r.f28753d).inflate(c8862f.f37066z, (ViewGroup) null);
            int i8 = c7148r.f28750a ? c8862f.f37036A : c8862f.f37037B;
            Object obj = c7148r.f28762m;
            ?? r8 = obj;
            if (obj == null) {
                r8 = new C8861e((ContextThemeWrapper) c7148r.f28752c, i8, R.id.text1, null);
            }
            c8862f.f37063w = r8;
            c8862f.f37064x = c7148r.f28751b;
            if (((DialogInterface.OnClickListener) c7148r.f28763n) != null) {
                alertController$RecycleListView.setOnItemClickListener(new C8859c(c7148r, c8862f));
            }
            if (c7148r.f28750a) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c8862f.f37045e = alertController$RecycleListView;
        }
        View view2 = (View) c7148r.f28764o;
        if (view2 != null) {
            c8862f.f37046f = view2;
            c8862f.f37047g = false;
        }
        dialogInterfaceC8864h.setCancelable(true);
        dialogInterfaceC8864h.setCanceledOnTouchOutside(true);
        dialogInterfaceC8864h.setOnCancelListener(null);
        dialogInterfaceC8864h.setOnDismissListener(null);
        DialogInterfaceOnKeyListenerC10318n dialogInterfaceOnKeyListenerC10318n = (DialogInterfaceOnKeyListenerC10318n) c7148r.f28761l;
        if (dialogInterfaceOnKeyListenerC10318n != null) {
            dialogInterfaceC8864h.setOnKeyListener(dialogInterfaceOnKeyListenerC10318n);
        }
        return dialogInterfaceC8864h;
    }

    public Context getContext() {
        return (ContextThemeWrapper) this.f37067a.f28752c;
    }

    public C8863g setNegativeButton(int i8, DialogInterface.OnClickListener onClickListener) {
        C7148r c7148r = this.f37067a;
        c7148r.f28759j = ((ContextThemeWrapper) c7148r.f28752c).getText(i8);
        c7148r.f28760k = onClickListener;
        return this;
    }

    public C8863g setPositiveButton(int i8, DialogInterface.OnClickListener onClickListener) {
        C7148r c7148r = this.f37067a;
        c7148r.f28757h = ((ContextThemeWrapper) c7148r.f28752c).getText(i8);
        c7148r.f28758i = onClickListener;
        return this;
    }

    public C8863g setTitle(CharSequence charSequence) {
        this.f37067a.f28755f = charSequence;
        return this;
    }

    public C8863g setView(View view) {
        this.f37067a.f28764o = view;
        return this;
    }

    public C8863g(Context context, int i8) {
        this.f37067a = new C7148r(new ContextThemeWrapper(context, DialogInterfaceC8864h.m14700i(context, i8)));
        this.f37068b = i8;
    }
}

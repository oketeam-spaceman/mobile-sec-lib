package com.threatmetrix.TrustDefender.RL;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.threatmetrix.internal.rl.profiling.jhhjhjj;
import com.threatmetrix.internal.rl.profiling.jhjjhjj;
import com.threatmetrix.internal.rl.profiling.jjhjhjj;
import com.threatmetrix.internal.rl.profiling.jjjjhjj;
import com.threatmetrix.internal.rl.profiling.vvwwwvw;
import java.util.List;

/* loaded from: classes8.dex */
public interface IInternalService extends IInterface {

    public static class Default implements IInternalService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.threatmetrix.TrustDefender.RL.IInternalService
        public List<String> getResults(List<String> list) throws RemoteException {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IInternalService {
        public static final int a00610061aaaa = 1;
        private static final String aa0061aaaa = vvwwwvw.qq0071q0071qq0071("N[Z\u001ccXcWThb[kjbr)PosrtEgiisjlz7\\W:VW}\u0005v\u0005\u0002u\u0002i|\u000b\u0010\u0004~\u0002", (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266930)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039757), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396205));

        public private static class nnennnn implements IInternalService {
            public static IInternalService sDefaultImpl;
            private IBinder aaa0061aaa;

            public nnennnn(IBinder iBinder) {
                this.aaa0061aaa = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.aaa0061aaa;
            }

            public String getInterfaceDescriptor() {
                return vvwwwvw.qq0071q0071qq0071("{aGS\u0002\u0002u0\u0018\u0003\bi@*)$#!+6 j\"O8\u0013eCPELZ\\\u001a\u001dhw\u0006b7\u001fk~Q+$0\rR,", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396091), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396107), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039558));
            }

            @Override // com.threatmetrix.TrustDefender.RL.IInternalService
            public List<String> getResults(List<String> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(vvwwwvw.qq0071q0071qq0071("LYX\u001aaVaURf`Yih`p'NmqprCeggqhjx5ZU8TU{\u0003t\u0003\u007fs\u007fgz\t\u000e\u0002|\u007f", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396007), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039650), (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124024))));
                    parcelObtain.writeStringList(list);
                    if (!this.aaa0061aaa.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getResults(list);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, vvwwwvw.qqqq0071qq0071(":EF\u0006G:G9@RNEOLFTt\u001a;=66\t)53?40<z\u001eC$BAafZfm_mS`lseJK", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396025), (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396203)));
        }

        public static IInternalService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(vvwwwvw.qqqq0071qq0071("\u0012p<i\u007f>hc8\u0010\u0003`@<\u001b\r\t\u001d\u0014*a\u000e\b!On\u00192a\u007f[!769j5[ONJT-\u0002\u000e\u0007Sx%B", (char) (jjhjhjj.q00710071qq0071q0071() ^ (-1135124125)), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039553)));
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IInternalService)) ? new nnennnn(iBinder) : (IInternalService) iInterfaceQueryLocalInterface;
        }

        public static IInternalService getDefaultImpl() {
            return nnennnn.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IInternalService iInternalService) {
            if (nnennnn.sDefaultImpl != null) {
                throw new IllegalStateException(vvwwwvw.qqqq0071qq0071("UFT#CC=PFM!DFA{{q41;:20j>@1*+", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396081), (char) (jjjjhjj.q0071q00710071qq0071() ^ (-989266927))));
            }
            if (iInternalService == null) {
                return false;
            }
            nnennnn.sDefaultImpl = iInternalService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            String strQqqq0071qq0071 = vvwwwvw.qqqq0071qq0071("kxw9\u0001u\u0001tauohxwo\u007fFm\r\u0011\u0010\u0012b\u0005vv\u0001wy\bDitWst\u001b\"\u0014\"\u000f\u0003\u000fv\n\u0018\u001d\u0011\u001c\u001f", (char) (jhjjhjj.qqqqq0071q0071() ^ 2089396196), (char) (jhhjhjj.qq00710071q0071q0071() ^ 1602039558));
            if (i2 != 1) {
                if (i2 != 1598968902) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                parcel2.writeString(strQqqq0071qq0071);
                return true;
            }
            parcel.enforceInterface(strQqqq0071qq0071);
            List<String> results = getResults(parcel.createStringArrayList());
            parcel2.writeNoException();
            parcel2.writeStringList(results);
            return true;
        }
    }

    List<String> getResults(List<String> list) throws RemoteException;
}
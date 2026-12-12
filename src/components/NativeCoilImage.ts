import type {
    HostComponent,
    ViewProps
} from 'react-native'
import { codegenNativeComponent } from 'react-native'

export interface NativeProps extends ViewProps {
    sourceUrl?: string,
    resizeMode?: string
}

export default codegenNativeComponent<NativeProps>(
    'CoilImage'
) as HostComponent<NativeProps>

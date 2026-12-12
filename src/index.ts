import PixlogSDKType from './RNPixlogSDKType'
import NativeModule from './NativeRNPixlogSDK'
import { NativeCoilImage } from './components'

export type { CoilImageProps } from './components'

const SDK: PixlogSDKType = {
    greeting: function (name: string): string {
        return NativeModule.greeting(name)
    },
    push: function (screenName: string, data: Object | null): void {
        NativeModule.push(screenName, data)
    },
    pop: function (): void {
        NativeModule.pop()
    },
    CoilImage: NativeCoilImage,
}

export default SDK
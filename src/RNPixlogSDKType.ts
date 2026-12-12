
import type { ComponentType } from 'react'
import type { CoilImageProps } from './components/Component.type'

export default interface RNPixlogSDKType {
    greeting: (name: string) => string;
    push: (screenName: string, data: object | null) => void;
    pop: () => void;
    CoilImage: ComponentType<CoilImageProps>;
}
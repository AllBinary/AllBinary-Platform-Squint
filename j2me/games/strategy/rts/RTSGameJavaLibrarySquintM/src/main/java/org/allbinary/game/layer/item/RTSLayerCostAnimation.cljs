;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2003 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot 
;;   
;; Generated Code Do Not Modify
;; package org.allbinary.game.layer.item

(ns RTSLayerCostAnimation (:require-macros [JR]))

(JR/register 'RTSLayerCostAnimation 'Animation '[TechEventListenerInterface UpdateMyFontInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :primitiveLongUtil nil)
  (JR/fdefault this :DOLLAR nil)
  (JR/fdefault this :image nil)
  (JR/fdefault this :layerInterfaceFactoryInterface nil)
  (JR/fdefault this :myFontProcessor nil)
  (JR/fdefault this :costString nil)
  (JR/fdefault this :len 0)
  (JR/fdefault this :adjustedCostX 0)
  (JR/fdefault this :fontHeight 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :primitiveLongUtil (JR/scall 'PrimitiveLongUtil :jm_createPowerOfTen_1 10000))
    (JR/fset this :DOLLAR "$")
    (JR/fset this :myFontProcessor (UpdateMyFontProcessor/jnew_1 this))
    (JR/fset this :costString (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_CHAR_ARRAY))
    (JR/fset this :fontHeight 0)
  this)

    
(defn jinit_2 [this p_image p_layerInterfaceFactoryInterface]
  (let [ l_image (volatile! p_image) l_layerInterfaceFactoryInterface (volatile! p_layerInterfaceFactoryInterface)]
    (Animation/jinit_0 this) (jinitfields this)
        (JR/fset this :image @l_image)
        (JR/fset this :layerInterfaceFactoryInterface @l_layerInterfaceFactoryInterface)
        (JR/invoke this :jm_update_0))
  this)

(defn jnew_2 [p_image p_layerInterfaceFactoryInterface ]
  (let [o (JR/alloc 'RTSLayerCostAnimation)] (jinit_2 o p_image p_layerInterfaceFactoryInterface) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil)]
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (JR/fset this :fontHeight (JR/invoke @l_font :jm_getHeight_0))
        (JR/fset this :adjustedCostX (JR/invoke @l_font :jm_stringWidth_1 (JR/fget this :DOLLAR)))
        (JR/fset this :myFontProcessor (JR/scall 'MyFontProcessor :jm_getInstance_0))))
(JR/signature 'RTSLayerCostAnimation :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_onEvent_1 [this p_event]
  (let [ l_event (volatile! p_event)]
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :PERFORMANCE_MESSAGE) this)))
(JR/signature 'RTSLayerCostAnimation :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_onTechEvent_1 [this p_event]
  (let [ l_event (volatile! p_event) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke this :jm_update_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "onTechEvent" @l_e)) :else (throw jt)))))))
(JR/signature 'RTSLayerCostAnimation :jm_onTechEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onTechEvent_1)

    
(defn jm_update_0 [this]
  (let []
        (JR/fset this :len 0)
        (JR/fset this :costString (JR/invoke (JR/fget this :primitiveLongUtil) :jm_getCharArray_1 (JR/invoke (JR/fget this :layerInterfaceFactoryInterface) :jm_getCost_0)))
        (JR/fset this :len (JR/invoke (JR/fget this :primitiveLongUtil) :jm_getCurrentTotalDigits_0))))

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y) l_adjustedCostY (volatile! nil) l_xa (volatile! nil)]
        (JR/invoke (JR/fget this :myFontProcessor) :jm_process_1 @l_graphics)
        (JR/invoke-super 'Animation this :jm_paintXY_3 @l_graphics @l_x @l_y)
        (vreset! l_adjustedCostY (int (JR/unchecked-subtract (JR/invoke (JR/fget this :image) :jm_getHeight_0) (JR/fget this :fontHeight))))
        (vreset! l_xa (int (JR/unchecked-add @l_x 2)))
        (JR/invoke @l_graphics :jm_drawString_4 (JR/fget this :DOLLAR) @l_xa (int (JR/unchecked-add @l_y @l_adjustedCostY)) 0)
        (JR/invoke @l_graphics :jm_drawChars_6 (JR/fget this :costString) 0 (JR/fget this :len) (int (JR/unchecked-add @l_x (JR/fget this :adjustedCostX))) (int (JR/unchecked-add @l_y @l_adjustedCostY)) 0)))
(JR/signature 'RTSLayerCostAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)




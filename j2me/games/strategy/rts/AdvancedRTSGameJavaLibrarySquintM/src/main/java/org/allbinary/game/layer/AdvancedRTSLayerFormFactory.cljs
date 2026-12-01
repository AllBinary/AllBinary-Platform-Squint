;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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
;; package org.allbinary.game.layer

(ns AdvancedRTSLayerFormFactory (:require-macros [JR]))

(JR/register 'AdvancedRTSLayerFormFactory 'RTSLayerFormFactory '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :scrollSelectionForm nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_label p_itemArrayFactoryInterface]
  (let [ l_label (volatile! p_label) l_itemArrayFactoryInterface (volatile! p_itemArrayFactoryInterface) l_scrollSelectionForm (volatile! nil) l_items (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
    (RTSLayerFormFactory/jinit_0 this) (jinitfields this)
        (vreset! l_scrollSelectionForm (JR/scall 'ScrollSelectionForm :jm_getNullScrollSelectionForm_0))
        (try (do
            (vreset! l_items (JR/invoke @l_itemArrayFactoryInterface :jm_getItems_0))
            (vreset! l_scrollSelectionForm (JR/scall 'RTSScrollSelectionFormFactory :jm_getInstance_2 @l_label @l_items)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :CONSTRUCTOR) @l_e)) :else (throw jt)))))
        (JR/fset this :scrollSelectionForm @l_scrollSelectionForm))
  this)

(defn jnew_2 [p_label p_itemArrayFactoryInterface ]
  (let [o (JR/alloc 'AdvancedRTSLayerFormFactory)] (jinit_2 o p_label p_itemArrayFactoryInterface) o))

    
(defn jm_getInstance_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/fget this :scrollSelectionForm)))
(JR/signature 'AdvancedRTSLayerFormFactory :jm_getInstance_1 "Lorg/allbinary/game/layer/RTSLayer;" 'jm_getInstance_1)




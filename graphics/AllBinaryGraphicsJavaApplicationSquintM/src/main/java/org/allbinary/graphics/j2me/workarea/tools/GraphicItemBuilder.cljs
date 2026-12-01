;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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
;; package org.allbinary.graphics.j2me.workarea.tools

(ns GraphicItemBuilder (:require-macros [JR]))

(JR/register 'GraphicItemBuilder nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GraphicItemBuilder)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [p_node]
  (let [this nil l_node (volatile! p_node) l_graphicItemName (volatile! nil)]
        (vreset! l_graphicItemName (JR/invoke @l_node :jm_getNodeName_0))
        (if (== (JR/invoke @l_graphicItemName :jm_compareTo_1 (JR/fget (JR/scall 'PointsDomUtil :jm_getInstance_0) :LINES)) 0)
            (do
            (LinesGraphicItem/jnew_1 @l_node))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Graphic Item Does Not Exist: ") (JR/s @l_graphicItemName))))))))




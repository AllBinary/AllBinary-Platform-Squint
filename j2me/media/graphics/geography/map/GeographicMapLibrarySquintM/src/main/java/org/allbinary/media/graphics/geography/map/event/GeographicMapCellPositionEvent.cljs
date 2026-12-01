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
;; package org.allbinary.media.graphics.geography.map.event

(ns GeographicMapCellPositionEvent (:require-macros [JR]))

(JR/register 'GeographicMapCellPositionEvent 'AllBinaryEventObject '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :geographicMapCellPosition nil)
    (JR/fset this :geographicMapCellPosition (JR/fget (JR/scall 'CellPositionFactory :jm_getInstance_0) :NONE))
  this)

    
(defn jinit_2 [this p_anyType p_geographicMapCellPosition]
  (let [ l_anyType (volatile! p_anyType) l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (AllBinaryEventObject/jinit_1 this @l_anyType) (jinitfields this)
        (JR/fset this :geographicMapCellPosition @l_geographicMapCellPosition))
  this)

(defn jnew_2 [p_anyType p_geographicMapCellPosition ]
  (let [o (JR/alloc 'GeographicMapCellPositionEvent)] (jinit_2 o p_anyType p_geographicMapCellPosition) o))

    
(defn jm_init_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        (JR/invoke this :jm_setSource_1 @l_anyType)))
(JR/signature 'GeographicMapCellPositionEvent :jm_init_1 "Ljava/lang/Object;" 'jm_init_1)

    
(defn jm_setGeographicMapCellPosition_1 [this p_geographicMapCellPosition]
  (let [ l_geographicMapCellPosition (volatile! p_geographicMapCellPosition)]
        (JR/fset this :geographicMapCellPosition @l_geographicMapCellPosition)))
(JR/signature 'GeographicMapCellPositionEvent :jm_setGeographicMapCellPosition_1 "Lorg/allbinary/media/graphics/geography/map/GeographicMapCellPosition;" 'jm_setGeographicMapCellPosition_1)

    
(defn jm_getGeographicMapCellPosition_0 [this]
  (let []
        (JR/fget this :geographicMapCellPosition)))

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "CellPositionEvent: ")
        (JR/invoke @l_stringBuffer :jm_append_1 "\nGeographicMapCellPosition: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 (JR/invoke this :jm_getGeographicMapCellPosition_0)))
        (JR/to-string-of @l_stringBuffer)))




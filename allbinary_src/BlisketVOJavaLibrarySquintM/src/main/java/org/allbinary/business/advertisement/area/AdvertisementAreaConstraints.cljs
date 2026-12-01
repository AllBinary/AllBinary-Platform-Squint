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
;; package org.allbinary.business.advertisement.area

(ns AdvertisementAreaConstraints (:require-macros [JR]))

(JR/register 'AdvertisementAreaConstraints nil '[AdvertisementAreaConstraintsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :displayInBrowserContraintsInterface nil)
  (JR/fdefault this :twoDimensionConstraintsInterface nil)
  this)

    
(defn jinit_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_node (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'AdvertisementAreaData :jm_getInstance_0) :NAME) (JR/invoke @l_document :jm_getChildNodes_0)))
        (JR/fset this :displayInBrowserContraintsInterface (DisplayInBrowserContraints/jnew_1 @l_node))
        (JR/fset this :twoDimensionConstraintsInterface (TwoDimensionalConstraint/jnew_1 @l_node)))
  this)

(defn jnew_1 [p_document ]
  (let [o (JR/alloc 'AdvertisementAreaConstraints)] (jinit_1 o p_document) o))

    
(defn jm_setDisplayInBrowserContraints_1 [this p_displayInBrowserContraintsInterface]
  (let [ l_displayInBrowserContraintsInterface (volatile! p_displayInBrowserContraintsInterface)]
        (JR/fset this :displayInBrowserContraintsInterface @l_displayInBrowserContraintsInterface)))
(JR/signature 'AdvertisementAreaConstraints :jm_setDisplayInBrowserContraints_1 "Lorg/allbinary/logic/control/contraints/display/browser/DisplayInBrowserContraintsInterface;" 'jm_setDisplayInBrowserContraints_1)

    
(defn jm_getTwoDimensionContraints_1 [this p_twoDimensionConstraintsInterface]
  (let [ l_twoDimensionConstraintsInterface (volatile! p_twoDimensionConstraintsInterface)]
        (JR/fset this :twoDimensionConstraintsInterface @l_twoDimensionConstraintsInterface)))
(JR/signature 'AdvertisementAreaConstraints :jm_getTwoDimensionContraints_1 "Lorg/allbinary/logic/control/contraints/size/TwoDimensionalConstraintInterface;" 'jm_getTwoDimensionContraints_1)

    
(defn jm_getDisplayInBrowserContraints_0 [this]
  (let []
        (JR/fget this :displayInBrowserContraintsInterface)))

    
(defn jm_getTwoDimensionContraints_0 [this]
  (let []
        (JR/fget this :twoDimensionConstraintsInterface)))




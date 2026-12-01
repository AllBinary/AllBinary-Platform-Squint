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
;; package org.allbinary.logic.visual.transform.info.objectConfig

(ns OverrideStoreTransformInfoObjectConfig (:require-macros [JR]))

(JR/register 'OverrideStoreTransformInfoObjectConfig 'GenericStoreTransformInfoObjectConfig '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2 [this p_abeClientInformation p_transformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (GenericStoreTransformInfoObjectConfig/jinit_2 this @l_abeClientInformation @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_2 [p_abeClientInformation p_transformInfoInterface ]
  (let [o (JR/alloc 'OverrideStoreTransformInfoObjectConfig)] (jinit_2 o p_abeClientInformation p_transformInfoInterface) o))

    
(defn jinit_3 [this p_abeClientInformation p_transformInfoInterface p_document]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_document (volatile! p_document)]
        (GenericStoreTransformInfoObjectConfig/jinit_3 this @l_abeClientInformation @l_transformInfoInterface @l_document) (jinitfields this)
        (JR/invoke this :jm_setDocument_1 (JR/invoke this :jm_generate_1 (JR/invoke this :jm_toXmlDoc_0))))
  this)

(defn jnew_3 [p_abeClientInformation p_transformInfoInterface p_document ]
  (let [o (JR/alloc 'OverrideStoreTransformInfoObjectConfig)] (jinit_3 o p_abeClientInformation p_transformInfoInterface p_document) o))

    
(defn jinit_4 [this p_abeClientInformation p_transformInfoInterface p_name p_type]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface) l_name (volatile! p_name) l_type (volatile! p_type)]
        (GenericStoreTransformInfoObjectConfig/jinit_4 this @l_abeClientInformation @l_transformInfoInterface @l_name @l_type) (jinitfields this)
        (JR/invoke this :jm_setDocument_1 (JR/invoke this :jm_generate_1 (JR/invoke this :jm_toXmlDoc_0))))
  this)

(defn jnew_4 [p_abeClientInformation p_transformInfoInterface p_name p_type ]
  (let [o (JR/alloc 'OverrideStoreTransformInfoObjectConfig)] (jinit_4 o p_abeClientInformation p_transformInfoInterface p_name p_type) o))

    
(defn jm_generate_1 [this p_objectConfigDocument]
  (let [ l_objectConfigDocument (volatile! p_objectConfigDocument) l_newObjectConfigDocument (volatile! nil)]
        (vreset! l_newObjectConfigDocument (JR/invoke-super 'GenericStoreTransformInfoObjectConfig this :jm_generate_1 @l_objectConfigDocument))
        @l_newObjectConfigDocument))
(JR/signature 'OverrideStoreTransformInfoObjectConfig :jm_generate_1 "Lorg/w3c/dom/Document;" 'jm_generate_1)




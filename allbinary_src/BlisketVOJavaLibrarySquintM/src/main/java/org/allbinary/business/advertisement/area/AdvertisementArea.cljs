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

(ns AdvertisementArea (:require-macros [JR]))

(JR/register 'AdvertisementArea nil '[AdvertisementAreaInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :storeName nil)
  (JR/fdefault this :description nil)
  (JR/fdefault this :advertisementAreaConstraintsInterface nil)
  (JR/fdefault this :campaign nil)
  this)

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_constraintsDomString (volatile! nil) l_document (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :name (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'AdvertisementAreaData :jm_getInstance_0) :NAME)))
        (JR/fset this :storeName (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (JR/fset this :description (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'AdvertisementAreaData :jm_getInstance_0) :DESCRIPTION)))
        (vreset! l_constraintsDomString (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'AdvertisementAreaData :jm_getInstance_0) :CONSTRAINTS)))
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 @l_constraintsDomString))
        (JR/fset this :advertisementAreaConstraintsInterface (AdvertisementAreaConstraints/jnew_1 @l_document))
        (JR/fset this :campaign (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'AdvertisementCampaignData :jm_getInstance_0) :NAME))))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'AdvertisementArea)] (jinit_1 o p_hashMap) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getStoreName_0 [this]
  (let []
        (JR/fget this :storeName)))

    
(defn jm_getDescription_0 [this]
  (let []
        (JR/fget this :description)))

    
(defn jm_getConstraints_0 [this]
  (let []
        (JR/fget this :advertisementAreaConstraintsInterface)))

    
(defn jm_getCampaign_0 [this]
  (let []
        (JR/fget this :campaign)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :name @l_name)))
(JR/signature 'AdvertisementArea :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_setStoreName_1 [this p_storeName]
  (let [ l_storeName (volatile! p_storeName)]
        (JR/fset this :storeName @l_storeName)))
(JR/signature 'AdvertisementArea :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_setDescription_1 [this p_description]
  (let [ l_description (volatile! p_description)]
        (JR/fset this :description @l_description)))
(JR/signature 'AdvertisementArea :jm_setDescription_1 "Ljava/lang/String;" 'jm_setDescription_1)

    
(defn jm_setConstraints_1 [this p_advertisementConstraintsInterface]
  (let [ l_advertisementConstraintsInterface (volatile! p_advertisementConstraintsInterface)]
        (JR/fset this :advertisementAreaConstraintsInterface (JR/fget this :advertisementAreaConstraintsInterface))))
(JR/signature 'AdvertisementArea :jm_setConstraints_1 "Lorg/allbinary/business/advertisement/area/AdvertisementAreaConstraintsInterface;" 'jm_setConstraints_1)

    
(defn jm_setCampaign_1 [this p_campaign]
  (let [ l_campaign (volatile! p_campaign)]
        (JR/fset this :campaign @l_campaign)))
(JR/signature 'AdvertisementArea :jm_setCampaign_1 "Ljava/lang/String;" 'jm_setCampaign_1)




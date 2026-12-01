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
;; package org.allbinary.business.advertisement.campaign

(ns AdvertisementCampaign (:require-macros [JR]))

(JR/register 'AdvertisementCampaign nil '[AdvertisementCampaignInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :hashMap nil)
  this)

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (JR/fset this :hashMap @l_hashMap))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'AdvertisementCampaign)] (jinit_1 o p_hashMap) o))

    
(defn jm_getComponent_0 [this]
  (let []
        nil))

    
(defn jm_getName_0 [this]
  (let []
        (JR/invoke (JR/fget this :hashMap) :jm_get_1 (JR/fget (JR/scall 'AdvertisementCampaignData :jm_getInstance_0) :NAME))))

    
(defn jm_setComponentName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/invoke (JR/fget this :hashMap) :jm_put_2 (JR/sget 'DynamicObjectData "NAME") @l_name)))
(JR/signature 'AdvertisementCampaign :jm_setComponentName_1 "Ljava/lang/String;" 'jm_setComponentName_1)

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/invoke (JR/fget this :hashMap) :jm_put_2 (JR/fget (JR/scall 'AdvertisementCampaignData :jm_getInstance_0) :NAME) @l_name)))
(JR/signature 'AdvertisementCampaign :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_search_1 [this p_advertisementSearchInterface]
  (let [ l_advertisementSearchInterface (volatile! p_advertisementSearchInterface)]
        nil))
(JR/signature 'AdvertisementCampaign :jm_search_1 "Lorg/allbinary/business/advertisement/search/AdvertisementSearchInterface;" 'jm_search_1)




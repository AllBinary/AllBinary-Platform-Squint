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

(ns AdvertisementCampaigns (:require-macros [JR]))

(JR/register 'AdvertisementCampaigns nil '[AdvertisementCampaignsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :advertisementsVector nil)
  this)

    
(defn jinit_1 [this p_vector]
  (let [ l_vector (volatile! p_vector)]
    nil (jinitfields this)
        (JR/fset this :advertisementsVector (JR/fget this :advertisementsVector)))
  this)

(defn jnew_1 [p_vector ]
  (let [o (JR/alloc 'AdvertisementCampaigns)] (jinit_1 o p_vector) o))

    
(defn jm_add_1 [this p_advertisementInterface]
  (let [ l_advertisementInterface (volatile! p_advertisementInterface)]
        (JR/invoke (JR/fget this :advertisementsVector) :jm_add_1 @l_advertisementInterface)))
(JR/signature 'AdvertisementCampaigns :jm_add_1 "Lorg/allbinary/business/advertisement/AdvertisementInterface;" 'jm_add_1)

    
(defn jm_get_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :advertisementsVector) :jm_get_1 @l_index)))
(JR/signature 'AdvertisementCampaigns :jm_get_1 "I" 'jm_get_1)

    
(defn jm_size_0 [this]
  (let []
        (JR/invoke (JR/fget this :advertisementsVector) :jm_size_0)))

    
(defn jm_isEnabled_0 [this]
  (let []
        true))

    
(defn jm_search_1 [this p_advertisementSearchInterface]
  (let [ l_advertisementSearchInterface (volatile! p_advertisementSearchInterface)]
        nil))
(JR/signature 'AdvertisementCampaigns :jm_search_1 "Lorg/allbinary/business/advertisement/search/AdvertisementSearchInterface;" 'jm_search_1)




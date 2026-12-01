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
;; package org.allbinary.business.advertisement

(ns Advertisement (:require-macros [JR]))

(JR/register 'Advertisement nil '[AdvertisementInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :artist nil)
  (JR/fdefault this :artistLink nil)
  (JR/fdefault this :title nil)
  (JR/fdefault this :dateAdded nil)
  (JR/fdefault this :directory nil)
  (JR/fdefault this :framedLink nil)
  (JR/fdefault this :rank 0)
  (JR/fdefault this :listPrice nil)
  (JR/fdefault this :ourPrice nil)
  (JR/fdefault this :image nil)
  (JR/fdefault this :product nil)
  (JR/fdefault this :thumbnail nil)
  (JR/fdefault this :displayInBrowserContraintsInterface nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :displayInBrowserContraintsInterface nil))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Advertisement)] (jinit_0 o) o))

    
(defn jm_getArtist_0 [this]
  (let []
        (JR/fget this :artist)))

    
(defn jm_setArtist_1 [this p_artist]
  (let [ l_artist (volatile! p_artist)]
        (JR/fset this :artist @l_artist)))
(JR/signature 'Advertisement :jm_setArtist_1 "Ljava/lang/String;" 'jm_setArtist_1)

    
(defn jm_getArtistLink_0 [this]
  (let []
        (JR/fget this :artistLink)))

    
(defn jm_setArtistLink_1 [this p_artistLink]
  (let [ l_artistLink (volatile! p_artistLink)]
        (JR/fset this :artistLink @l_artistLink)))
(JR/signature 'Advertisement :jm_setArtistLink_1 "Ljava/lang/String;" 'jm_setArtistLink_1)

    
(defn jm_getTitle_0 [this]
  (let []
        (JR/fget this :title)))

    
(defn jm_setTitle_1 [this p_title]
  (let [ l_title (volatile! p_title)]
        (JR/fset this :title @l_title)))
(JR/signature 'Advertisement :jm_setTitle_1 "Ljava/lang/String;" 'jm_setTitle_1)

    
(defn jm_getDateAdded_0 [this]
  (let []
        (JR/fget this :dateAdded)))

    
(defn jm_setDateAdded_1 [this p_dateAdded]
  (let [ l_dateAdded (volatile! p_dateAdded)]
        (JR/fset this :dateAdded @l_dateAdded)))
(JR/signature 'Advertisement :jm_setDateAdded_1 "Ljava/lang/String;" 'jm_setDateAdded_1)

    
(defn jm_getDirectory_0 [this]
  (let []
        (JR/fget this :directory)))

    
(defn jm_setDirectory_1 [this p_directory]
  (let [ l_directory (volatile! p_directory)]
        (JR/fset this :directory @l_directory)))
(JR/signature 'Advertisement :jm_setDirectory_1 "Ljava/lang/String;" 'jm_setDirectory_1)

    
(defn jm_getFramedLink_0 [this]
  (let []
        (JR/fget this :framedLink)))

    
(defn jm_setFramedLink_1 [this p_framedLink]
  (let [ l_framedLink (volatile! p_framedLink)]
        (JR/fset this :framedLink @l_framedLink)))
(JR/signature 'Advertisement :jm_setFramedLink_1 "Ljava/lang/String;" 'jm_setFramedLink_1)

    
(defn jm_getListPrice_0 [this]
  (let []
        (JR/fget this :listPrice)))

    
(defn jm_setListPrice_1 [this p_listPrice]
  (let [ l_listPrice (volatile! p_listPrice)]
        (JR/fset this :listPrice @l_listPrice)))
(JR/signature 'Advertisement :jm_setListPrice_1 "Lorg/allbinary/business/user/commerce/money/Money;" 'jm_setListPrice_1)

    
(defn jm_getOurPrice_0 [this]
  (let []
        (JR/fget this :ourPrice)))

    
(defn jm_setOurPrice_1 [this p_ourPrice]
  (let [ l_ourPrice (volatile! p_ourPrice)]
        (JR/fset this :ourPrice @l_ourPrice)))
(JR/signature 'Advertisement :jm_setOurPrice_1 "Lorg/allbinary/business/user/commerce/money/Money;" 'jm_setOurPrice_1)

    
(defn jm_getRank_0 [this]
  (let []
        (JR/fget this :rank)))

    
(defn jm_setRank_1 [this p_rank]
  (let [ l_rank (volatile! p_rank)]
        (JR/fset this :rank @l_rank)))
(JR/signature 'Advertisement :jm_setRank_1 "I" 'jm_setRank_1)

    
(defn jm_getImage_0 [this]
  (let []
        (JR/fget this :image)))

    
(defn jm_setImage_1 [this p_image]
  (let [ l_image (volatile! p_image)]
        (JR/fset this :image @l_image)))
(JR/signature 'Advertisement :jm_setImage_1 "Lorg/allbinary/business/advertisement/image/AdvertisementImageInterface;" 'jm_setImage_1)

    
(defn jm_getProduct_0 [this]
  (let []
        (JR/fget this :product)))

    
(defn jm_setProduct_1 [this p_product]
  (let [ l_product (volatile! p_product)]
        (JR/fset this :product @l_product)))
(JR/signature 'Advertisement :jm_setProduct_1 "Lorg/allbinary/business/advertisement/product/AdvertisementProductInterface;" 'jm_setProduct_1)

    
(defn jm_getThumbnail_0 [this]
  (let []
        (JR/fget this :thumbnail)))

    
(defn jm_setThumbnail_1 [this p_thumbnail]
  (let [ l_thumbnail (volatile! p_thumbnail)]
        (JR/fset this :thumbnail @l_thumbnail)))
(JR/signature 'Advertisement :jm_setThumbnail_1 "Lorg/allbinary/business/advertisement/thumbnail/AdvertisementThumbnailInterface;" 'jm_setThumbnail_1)

    
(defn jm_getDisplayInBrowserContraintsInterface_0 [this]
  (let []
        (JR/fget this :displayInBrowserContraintsInterface)))




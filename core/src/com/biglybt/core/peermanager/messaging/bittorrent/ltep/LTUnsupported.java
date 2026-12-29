/*
 * Copyright (C) Bigly Software, Inc, All Rights Reserved.
 *
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA 02111-1307  USA
 */

package com.biglybt.core.peermanager.messaging.bittorrent.ltep;

import com.biglybt.core.peermanager.messaging.Message;
import com.biglybt.core.peermanager.messaging.MessageException;
import com.biglybt.core.util.DirectByteBuffer;

public class 
LTUnsupported
implements LTMessage
{
	private final String 		id;
	
	protected
	LTUnsupported(
			String		_id )
	{
		id		= _id;
	}

	@Override
	public String
	getID()
	{
		return( id );
	}

	@Override
	public byte[]
	getIDBytes()
	{
		return( id.getBytes());
	}

	@Override
	public String
	getFeatureID()
	{
		return( LTMessage.LT_FEATURE_ID );
	}

	@Override
	public int
	getFeatureSubID()
	{
		return( -1 );
	}

	@Override
	public int
	getType()
	{
		return( Message.TYPE_PROTOCOL_PAYLOAD );
	}

	@Override
	public byte
	getVersion()
	{
		return( 0 );
	}

	@Override
	public String
	getDescription()
	{
		return( id ); 
	}

	public DirectByteBuffer[] 
	getData()
	{
		return( null ); 
	}


	public Message 
	deserialize( 
		DirectByteBuffer data, 
		byte version ) 

		throws MessageException
	{
		throw( new MessageException( "unsupported" ));
	}

	public void 
	destroy()
	{
	}
}

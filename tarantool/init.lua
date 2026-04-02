
box.cfg{}

box.once('schema_v1', function()

    local kv = box.schema.space.create('KV', {
        format = {
            {name = 'key',   type = 'string'},
            {name = 'value', type = 'varbinary', is_nullable = true},
        },
        if_not_exists = true,
    })

    kv:create_index('primary', {
        type   = 'TREE',
        unique = true,
        parts  = {{field = 'key', type = 'string'}},
        if_not_exists = true,
    })

    print('KV space and primary index created')
end)
